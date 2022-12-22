package utilisation

import (
	"encoding/json"
	"net/http"
	"time"

	"github.com/GoogleCloudPlatform/functions-framework-go/functions"
	"github.zhaw.ch/ServerlessBuddies/scad-laboratories/lab05/pkg/helper"
)

func init() {
	functions.HTTP("GetVehicleConfiguration", GetVehicleConfiguration)
}

func GetVehicleConfiguration(w http.ResponseWriter, r *http.Request) {
	if !helper.ValidateHttpGetApiRequest(w, r) {
		return
	}
	helper.SetCorsHeader(w)

	// Deserialize request
	var request VehicleConfigurationRequest
	err := json.NewDecoder(r.Body).Decode(&request)
	if err != nil {
		http.Error(w, err.Error(), http.StatusBadRequest)
		return
	}

	// Get possible configs by type/line
	candidates := GetVehicleConfiguarionsForLine(request.LineName, request.LineType)

	// Select config by time
	boardingTime, err := time.Parse(time.RFC3339, request.BoardingTime)

	if err != nil {
		http.Error(w, err.Error(), http.StatusBadRequest)
		return
	}

	vehicleConfiguration := selectVehicleConfigurationForBoardingTime(candidates, boardingTime)

	// Write response
	apiResponse := VehicleConfigurationResponse{
		LineName:             request.LineName,
		LineType:             request.LineType,
		BoardingTime:         request.BoardingTime,
		VehicleConfiguration: vehicleConfiguration,
	}

	w.WriteHeader(http.StatusOK)
	json.NewEncoder(w).Encode(apiResponse)
}

func selectVehicleConfigurationForBoardingTime(candidates []VehicleConfiguration, boardingTime time.Time) VehicleConfiguration {
	var usage float64
	hourOfDay := helper.Bound(boardingTime.Local().Hour(), 0, 23)

	if boardingTime.Weekday() == time.Saturday || boardingTime.Weekday() == time.Sunday {
		usage = weekendBaseUtilisation[hourOfDay]
	} else {
		usage = weekdayBaseUtilisation[hourOfDay]
	}

	index := helper.Min(int(float64((len(candidates)+1))*usage), len(candidates))

	return candidates[index]
}
