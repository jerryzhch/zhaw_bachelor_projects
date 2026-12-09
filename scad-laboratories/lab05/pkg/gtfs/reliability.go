package gtfs

import (
	"encoding/json"
	"net/http"
	"net/url"
	"time"
)

func reliability(stopId string, t time.Time) (float64, error) {
	r, err := http.Get("https://europe-west6-scadbuddy.cloudfunctions.net/Reliability?stop=" + stopId + "&time=" + url.QueryEscape(t.Format(time.RFC3339)))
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
