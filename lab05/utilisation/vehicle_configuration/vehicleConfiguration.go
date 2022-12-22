package vehicle_configuration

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
