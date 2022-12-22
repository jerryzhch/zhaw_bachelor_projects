package utilisation

import (
	"encoding/json"
	"net/http"
	"time"

	"github.com/GoogleCloudPlatform/functions-framework-go/functions"
	"github.zhaw.ch/ServerlessBuddies/scad-laboratories/lab05/pkg/helper"
)

func init() {
	functions.HTTP("GetUtilisation", GetUtilisation)
}

func GetUtilisation(w http.ResponseWriter, r *http.Request) {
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

	boardingTime, err := time.Parse(time.RFC3339, request.BoardingTime)

	if err != nil {
		http.Error(w, err.Error(), http.StatusBadRequest)
		return
	}

	var usage float64
	hourOfDay := helper.Bound(boardingTime.Local().Hour(), 0, 23)

	if boardingTime.Weekday() == time.Saturday || boardingTime.Weekday() == time.Sunday {
		usage = weekendBaseUtilisation[hourOfDay]
	} else {
		usage = weekdayBaseUtilisation[hourOfDay]
	}

	maxUsage := usage + 0.3
	minUsage := usage - 0.3

	wagonCount := len(request.VehicleConfiguration.Wagons)
	wagonsWithUtilisations := make([]WagonWithUtilisation, wagonCount)
	for index, element := range request.VehicleConfiguration.Wagons {
		l2 := 0.5 * float64(wagonCount)
		endOffset := helper.Min(index, wagonCount-index)

		wagonUsage := helper.BoundF((maxUsage-minUsage)/l2*float64(endOffset), 0.0, 1.0)

		wagonsWithUtilisations[index] = WagonWithUtilisation{
			Wagon:       element,
			Utilisation: wagonUsage,
		}
	}

	apiResponse := UtilisationResponse{
		WagonsWithUtilisation: wagonsWithUtilisations,
	}

	// Write response
	w.WriteHeader(http.StatusOK)
	json.NewEncoder(w).Encode(apiResponse)
}
