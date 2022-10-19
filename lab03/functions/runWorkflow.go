package p03

import (
	"encoding/json"
	"net/http"
)

func RunWorkflow(w http.ResponseWriter, r *http.Request) {
  var filteredFoods []Food

  for _, v := range vegetableFoods {
    filteredFoods = append(filteredFoods, v)
  }

  json.NewEncoder(w).Encode(filteredFoods)
}
