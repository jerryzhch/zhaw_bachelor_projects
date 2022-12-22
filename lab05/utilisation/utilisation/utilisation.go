package utilisation

import (
	"encoding/json"
	"net/http"
	"time"

	"github.com/GoogleCloudPlatform/functions-framework-go/functions"
	"github.zhaw.ch/ServerlessBuddies/scad-laboratories/lab05/pkg/helper"
)

// ......................Hour of day:    0    1    2    3    4    5    6    7    8    9   10   11   12   13   14   15   16   17   18   19   20   21   22   23
var weekdayBaseUtilisation = []float64{0.2, 0.1, 0.0, 0.0, 0.2, 0.4, 0.9, 1.0, 0.8, 0.6, 0.3, 0.2, 0.7, 0.6, 0.4, 0.3, 0.4, 0.8, 1.0, 0.7, 0.4, 0.4, 0.5, 0.3}
var weekendBaseUtilisation = []float64{0.4, 0.3, 0.0, 0.0, 0.0, 0.2, 0.4, 0.5, 0.5, 0.4, 0.2, 0.2, 0.3, 0.3, 0.3, 0.2, 0.3, 0.4, 0.5, 0.6, 0.7, 0.6, 0.6, 0.5}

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
