package p03

import (
	"net/http/httptest"
	"os"
	"testing"
)

func TestExecuteWorkflow(t *testing.T) {
	f, err := os.Open("payload.json")
	if err != nil {
		t.Fatal(err)
	}
	defer f.Close()

	req := httptest.NewRequest("POST", "/", f)
	req.Header.Add("Content-Type", "application/json")

	rr := httptest.NewRecorder()
	ExecuteWorkflow(rr, req)
}
