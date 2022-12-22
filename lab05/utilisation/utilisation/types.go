package utilisation

type VehicleConfigurationRequest struct {
	LineName     string `json:"lineName"`
	LineType     int    `json:"lineType"`
	BoardingTime string `json:"boardingTime"`
}

type VehicleConfigurationResponse struct {
	LineName             string               `json:"lineName"`
	LineType             int                  `json:"lineType"`
	BoardingTime         string               `json:"boardingTime"`
	VehicleConfiguration VehicleConfiguration `json:"vehicleConfiguration"`
}

type UtilisationRequest struct {
	LineName             string               `json:"lineName"`             // Display-Name of the line. Combination of line name and line type should be unique
	LineType             int                  `json:"lineType"`             // Integer indicating whether the line is a bus, train, tram etc. line
	BoardingTime         string               `json:"boardingTime"`         // Date + Time when the passenger boards
	VehicleConfiguration VehicleConfiguration `json:"vehicleConfiguration"` // The vehicle setup (list of wagons)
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
