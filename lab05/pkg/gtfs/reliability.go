package gtfs

import (
	"encoding/json"
	"net/http"
)

func reliability(stopId string) (float64, error) {
	r, err := http.Get("http://localhost:8081/Reliability?stop=" + stopId)
	if err != nil {
		return 0, err
	}
	defer r.Body.Close()

	var pred float64
	if err := json.NewDecoder(r.Body).Decode(&pred); err != nil {
		return 0, err
	}

	return pred, nil
}
