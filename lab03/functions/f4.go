package p03

import (
	"encoding/json"
	"net/http"
	"time"
)

func F4(w http.ResponseWriter, r *http.Request) {
	functionName := "f4"

	if r.Method == http.MethodHead {
		w.WriteHeader(http.StatusOK)
		return
	}

	if r.Method != http.MethodPost {
		http.Error(w, "method "+r.Method+" is not allowed", http.StatusMethodNotAllowed)
		return
	}

	var exchange FunctionExchange
	err := json.NewDecoder(r.Body).Decode(&exchange)
	if err != nil {
		http.Error(w, err.Error(), http.StatusBadRequest)
		return
	}

	time.Sleep(time.Second * time.Duration(exchange.Cost))
	exchange.Steps = append(exchange.Steps, map[string]string{functionName: "Hello from function " + functionName})

	w.WriteHeader(http.StatusOK)
	json.NewEncoder(w).Encode(exchange)
}
