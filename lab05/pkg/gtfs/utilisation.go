package gtfs

import (
	"bytes"
	"encoding/json"
	"net/http"
	"time"

	"github.zhaw.ch/ServerlessBuddies/scad-laboratories/lab05/pkg/utilisation"
)

func vehicleUtilisation() (*utilisation.UtilisationResponse, error) {
	vcr := utilisation.VehicleConfigurationRequest{
		LineName:     "S18",
		LineType:     2,
		BoardingTime: time.Now(),
	}

	b := &bytes.Buffer{}
	json.NewEncoder(b).Encode(vcr)

	r, err := http.Post("http://localhost:8082/GetVehicleConfiguration", "application/json", b)
	if err != nil {
		return nil, err
	}
	defer r.Body.Close()

	var confResp utilisation.VehicleConfigurationResponse
	json.NewDecoder(r.Body).Decode(&confResp)

	ur := utilisation.UtilisationRequest(confResp)

	b = &bytes.Buffer{}
	json.NewEncoder(b).Encode(ur)

	r, err = http.Post("http://localhost:8083/GetUtilisation", "application/json", b)
	if err != nil {
		return nil, err
	}
	defer r.Body.Close()

	var utilResp utilisation.UtilisationResponse
	json.NewDecoder(r.Body).Decode(&utilResp)
	return &utilResp, nil
}
