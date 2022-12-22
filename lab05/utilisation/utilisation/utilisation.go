package utilisation

import (
	"encoding/json"
	"net/http"

	"github.zhaw.ch/ServerlessBuddies/scad-laboratories/lab05/pkg/helper"
)

func GetVehicleConfiguration(w http.ResponseWriter, r *http.Request) {
	if !helper.ValidateHttpGetApiRequest(w, r) {
		return
	}
	helper.SetCorsHeader(w)

	// Deserialize request
	var request UtilisationRequest
	err := json.NewDecoder(r.Body).Decode(&request)
	if err != nil {
		http.Error(w, err.Error(), http.StatusBadRequest)
		return
	}

	wagonsWithUtilisations := make([]WagonWithUtilisation, len(request.VehicleConfiguration.Wagons))
	for index, element := range request.VehicleConfiguration.Wagons {
		wagonsWithUtilisations[index] = WagonWithUtilisation{
			Wagon:       element,
			Utilisation: 0.5,
		}
	}

	apiResponse := UtilisationResponse{
		WagonsWithUtilisation: wagonsWithUtilisations,
	}

	// Write response
	w.WriteHeader(http.StatusOK)
	json.NewEncoder(w).Encode(apiResponse)
}
