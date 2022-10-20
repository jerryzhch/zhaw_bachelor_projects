package p03

import (
	"bytes"
	"encoding/json"
	"fmt"
	"math/rand"
	"net/http"
	"strings"
	"time"

	jsonpatch "github.com/evanphx/json-patch/v5"
)

func ExecuteWorkflow(w http.ResponseWriter, r *http.Request) {
	var workflowResponse WorkflowResponse
	var statsChan = make(chan Stats, 1024)

	if r.Method != http.MethodPost {
		http.Error(w, "method "+r.Method+" is not allowed", http.StatusMethodNotAllowed)
		return
	}

	var workflow Workflow
	err := json.NewDecoder(r.Body).Decode(&workflow)
	if err != nil {
		http.Error(w, err.Error(), http.StatusBadRequest)
		return
	}

	if workflow.PreWarm {
		for k, v := range workflow.FunctionMapping {
			fmt.Printf("warming up function %s\n", k)

			start := time.Now()
			res, err := http.Head(v)
			if err != nil {
				statsChan <- Stats{
					Function:   k,
					ReqMethod:  "HEAD",
					RespTime:   -1,
					StatusCode: -1,
					Err:        err.Error(),
				}

				http.Error(w, err.Error(), http.StatusInternalServerError)
				return
			}
			defer res.Body.Close()

			statsChan <- Stats{
				Function:   k,
				ReqMethod:  "HEAD",
				RespTime:   float64(time.Since(start).Milliseconds()),
				StatusCode: res.StatusCode,
				Err:        "",
			}
		}
	}

	var exchangeResChan = make(chan FunctionExchange, 1024)
	var exchangeState = FunctionExchange{}

	steps := strings.Split(workflow.Chain, "-")
	for _, step := range steps {
		parallelCalls := strings.Split(step, "&")
		for _, parallelCall := range parallelCalls {
			call := ""
			orCalls := strings.Split(parallelCall, "|")
			if len(orCalls) > 1 {
				call = orCalls[rand.Intn(len(orCalls))]
			} else {
				call = orCalls[0]
			}

			go func(functionName string, exchange FunctionExchange, functionUrl string, cost int) {
				exchange.Cost = cost

				data, err := json.Marshal(exchange)
				if err != nil {
					http.Error(w, err.Error(), http.StatusInternalServerError)
					return
				}

				start := time.Now()

				resp, err := http.Post(functionUrl, "application/json", bytes.NewReader(data))
				if err != nil {
					statsChan <- Stats{
						Function:   functionName,
						ReqMethod:  "POST",
						RespTime:   -1,
						StatusCode: -1,
						Err:        err.Error(),
					}

					http.Error(w, err.Error(), http.StatusBadGateway)
					return
				}
				defer resp.Body.Close()

				var exchangeRes FunctionExchange = FunctionExchange{}
				err = json.NewDecoder(resp.Body).Decode(&exchangeRes)
				if err != nil {
					http.Error(w, err.Error(), http.StatusInternalServerError)
					return
				}

				statsChan <- Stats{
					Function:   functionName,
					ReqMethod:  "POST",
					RespTime:   float64(time.Since(start).Milliseconds()),
					StatusCode: resp.StatusCode,
					Err:        "",
				}

				exchangeResChan <- exchangeRes
			}(call, exchangeState, workflow.FunctionMapping[call], workflow.FunctionCosts[call])
		}

		if len(parallelCalls) == 1 {
			exchangeState = <-exchangeResChan
			continue
		}

		first := <-exchangeResChan
		for i := 1; i < len(parallelCalls); i++ {
			res := <-exchangeResChan

			j1, _ := json.Marshal(first)
			j2, _ := json.Marshal(res)
			r, _ := jsonpatch.MergeMergePatches(j1, j2)

			json.Unmarshal(r, &first)
		}

		exchangeState = first
	}

	workflowResponse.Result = exchangeState

	workflowResponse.Stats = make([]Stats, 0, len(statsChan))
	for len(statsChan) > 0 {
		workflowResponse.Stats = append(workflowResponse.Stats, <-statsChan)
	}

	w.WriteHeader(http.StatusOK)
	json.NewEncoder(w).Encode(workflowResponse)
}
