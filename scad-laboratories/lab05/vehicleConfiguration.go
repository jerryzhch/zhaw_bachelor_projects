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
	if os.Getenv("FUNCTION_TARGET") != "GetVehicleConfiguration" {
		return
	}

	functions.HTTP("GetVehicleConfiguration", GetVehicleConfiguration)
}

func GetVehicleConfiguration(w http.ResponseWriter, r *http.Request) {
	if !helper.ValidateHttpPostApiRequest(w, r) {
		return
	}
	helper.SetCorsHeader(w)

	// Deserialize request
	var request utilisation.VehicleConfigurationRequest
	err := json.NewDecoder(r.Body).Decode(&request)
	if err != nil {
		http.Error(w, err.Error(), http.StatusBadRequest)
		return
	}

	// Get possible configs by type/line
	candidates := utilisation.GetVehicleConfigurationsForLine(request.LineName, request.LineType)

	if err != nil {
		http.Error(w, err.Error(), http.StatusBadRequest)
		return
	}

	vehicleConfiguration := selectVehicleConfigurationForBoardingTime(candidates, request.BoardingTime)

	// Write response
	apiResponse := utilisation.VehicleConfigurationResponse{
		LineName:             request.LineName,
		LineType:             request.LineType,
		BoardingTime:         request.BoardingTime,
		VehicleConfiguration: vehicleConfiguration,
	}

	w.WriteHeader(http.StatusOK)
	json.NewEncoder(w).Encode(apiResponse)
}

func selectVehicleConfigurationForBoardingTime(candidates []utilisation.VehicleConfiguration, boardingTime time.Time) utilisation.VehicleConfiguration {
	var usage float64
	hourOfDay := helper.Bound(boardingTime.Local().Hour(), 0, 23)

	if boardingTime.Weekday() == time.Saturday || boardingTime.Weekday() == time.Sunday {
		usage = utilisation.WeekendBaseUtilisation[hourOfDay]
	} else {
		usage = utilisation.WeekdayBaseUtilisation[hourOfDay]
	}

	index := helper.Min(int(float64((len(candidates)+1))*usage), len(candidates)-1)

	return candidates[index]
}
