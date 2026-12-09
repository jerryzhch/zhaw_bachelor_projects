package utilisation

import "time"

type VehicleConfigurationRequest struct {
	LineName     string    `json:"lineName"`
	LineType     int       `json:"lineType"`
	BoardingTime time.Time `json:"boardingTime"`
}

type VehicleConfigurationResponse struct {
	LineName             string               `json:"lineName"`
	LineType             int                  `json:"lineType"`
	BoardingTime         time.Time            `json:"boardingTime"`
	VehicleConfiguration VehicleConfiguration `json:"vehicleConfiguration"`
}

type UtilisationRequest struct {
	LineName             string               `json:"lineName"`
	LineType             int                  `json:"lineType"`
	BoardingTime         time.Time            `json:"boardingTime"`
	VehicleConfiguration VehicleConfiguration `json:"vehicleConfiguration"`
}

type UtilisationResponse struct {
	WagonsWithUtilisation []WagonWithUtilisation `json:"wagonsWithUtilisation"`
}

type VehicleConfiguration struct {
	Name   string  `json:"name"`
	Wagons []Wagon `json:"wagons"`
}

type Wagon struct {
	WagonNumber            int `json:"wagonNumber"`
	AcceptsPassengers      int `json:"acceptsPassengers"`
	IsFirstClass           int `json:"isFirstClass"`
	IsSecondClass          int `json:"isSecondClass"`
	IsWheelchairAccessible int `json:"isWheelchairAccessible"`
	CanMoveToNextWagon     int `json:"canMoveToNextWagon"`
	CanMoveToPreviousWagon int `json:"canMoveToPreviousWagon"`
}

type WagonWithUtilisation struct {
	Wagon       Wagon   `json:"wagon"`
	Utilisation float64 `json:"utilisation"`
}
