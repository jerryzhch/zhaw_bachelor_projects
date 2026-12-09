package lab05

import (
	"encoding/json"
	"net/http"
	"os"
	"time"
	"log"

	"github.com/GoogleCloudPlatform/functions-framework-go/functions"
	"github.zhaw.ch/ServerlessBuddies/scad-laboratories/lab05/pkg/helper"
	"github.zhaw.ch/ServerlessBuddies/scad-laboratories/lab05/pkg/utilisation"
)

func init() {
	if os.Getenv("FUNCTION_TARGET") != "GetUtilisation" {
		return
	}

	functions.HTTP("GetUtilisation", GetUtilisation)
}

func GetUtilisation(w http.ResponseWriter, r *http.Request) {
	if !helper.ValidateHttpPostApiRequest(w, r) {
		return
	}
	helper.SetCorsHeader(w)

	// Deserialize request
	var request utilisation.UtilisationRequest
	err := json.NewDecoder(r.Body).Decode(&request)
	if err != nil {
		http.Error(w, err.Error(), http.StatusBadRequest)
		return
	}

	if err != nil {
		http.Error(w, err.Error(), http.StatusBadRequest)
		return
	}

	var usage float64
	hourOfDay := helper.Bound(request.BoardingTime.Local().Hour(), 0, 23)

	if request.BoardingTime.Weekday() == time.Saturday || request.BoardingTime.Weekday() == time.Sunday {
		usage = utilisation.WeekendBaseUtilisation[hourOfDay]
	} else {
		usage = utilisation.WeekdayBaseUtilisation[hourOfDay]
	}

	maxUsage := usage + 0.3
	minUsage := usage - 0.3

	offset := 0.0
	if maxUsage > 1.0 {
		offset = (maxUsage - 1.0) / 2.0
	}

	wagonCount := len(request.VehicleConfiguration.Wagons)
	wagonsWithUtilisations := make([]utilisation.WagonWithUtilisation, wagonCount)
	for index, element := range request.VehicleConfiguration.Wagons {
		l2 := 0.5 * float64(wagonCount)
		endOffset := helper.Min(index, wagonCount-index)

		wagonUsage := helper.BoundF(((maxUsage-minUsage)/l2*float64(endOffset)) + offset, 0.0, 1.0)

		wagonsWithUtilisations[index] = utilisation.WagonWithUtilisation{
			Wagon:       element,
			Utilisation: wagonUsage,
		}
	}

	apiResponse := utilisation.UtilisationResponse{
		WagonsWithUtilisation: wagonsWithUtilisations,
	}

	// Write response
	w.WriteHeader(http.StatusOK)
	json.NewEncoder(w).Encode(apiResponse)
}
