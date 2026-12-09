package p03

type Workflow struct {
	Chain           string            `json:"chain"`
	FunctionMapping map[string]string `json:"functionMappings"`
	FunctionCosts   map[string]int    `json:"functionCosts"`
	PreWarm         bool              `json:"preWarm"`
}

type FunctionExchange struct {
	Cost  int                 `json:"cost"`
	Steps []map[string]string `json:"steps"`
}

type Stats struct {
	Function   string  `json:"function"`
	ReqMethod  string  `json:"method"`
	RespTime   float64 `json:"respTime"`
	StatusCode int     `json:"statusCode"`
	Err        string  `json:"error"`
}

type WorkflowResponse struct {
	Result FunctionExchange `json:"result"`
	Stats  []Stats          `json:"stats"`
}

type Food struct {
	Id         int32
	Name       string
	SugarTotal float64
	Water      float64
	TotalLipid float64
	VitaminC   float64
}
