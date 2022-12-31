# Lab 5: Smart and sustainable Connection Inquiry System (CIS)
Authors: Jeremiah Agboola (agboojer), Jason Egger (eggerja1), Severin Zahler (zahlesev)

## Teaser-Flyer
![Teaser-Flyer](https://github.zhaw.ch/ServerlessBuddies/scad-laboratories/blob/a2327e4d95f50ca1686b5b9dfb7f5fd99959acfc/lab05/documentation/flyer.png "Teaser-Flyer")
[PDF Version](https://github.zhaw.ch/ServerlessBuddies/scad-laboratories/blob/main/lab05/clever-cis_flyer.pdf)

## Pitch-Video / Demo
TODO.

## Architecture
![Architecture Diagram](https://github.zhaw.ch/ServerlessBuddies/scad-laboratories/blob/3c5e0265b2be6cc6a30688a3fa581f78bd67aa80/lab05/documentation/architecture.png "Architecture Diagram")
### Frontend

### Cloud functions

### Cloud storage

## Setup instructions
- Prerequisits to run locally
- Commands to run locally

## Realization
### Sustainability (Non-Functional Characteristic)
Go for model training instead of Python.

### Connections


### Reliability (Functional Characteristic)
#### Function description
The reliability function predicts, how many minutes the vehicle will have at the start of the planned trip. This can help to decide between different routes, when one is clearly more reliable than another option.
For this, a machine learning approach was chosen: The historic data is analyzed for delays, and at which stop and at which time the delays occurred. This raw data is used to train a polynomial regression model (using the Vandermonde method). The resulting model is saved as binary file. The model is generated offline.

Before the ML model was realized using Go, another approach using Python with keras and Tensorflow was made. However, using Go we achieved a more efficient solution which also gits together better with the rest of the application.

The reliability cloud function is used for every connection inquiry, to read the matching params from the (small) binary model (given the ID of a stop), and interpolate the resulting expected delay for the requested time.

The code for the model generation is located here: [genmodel/main.go](https://github.zhaw.ch/ServerlessBuddies/scad-laboratories/blob/main/lab05/cmd/genmodel/main.go)

#### Usage
Example request (ID für Zürich Wiedikon):
```bash
curl -G -m 70 -X POST 'https://europe-west6-scadbuddy.cloudfunctions.net/Reliability' \
-d 'stop=8503011' \
-d 'time=2022-12-30T09:39:14Z' \
-H "Content-Type: application/json"
```

Response (delay in minutes):
```json
2.473974868903148
```

### Utilisation (Functional Characteristic)
Two cloud functions enrich the connection inquiries with information about how high the expected occupancy per wagon is, helping the customer when choosing where to board the train or tram. The two cloud functions are:

#### GetVehicleConfiguration
##### Function description
This cloud function supplies close-to-realistic data about which kind of vehicle can be expected on a given line at a given time. For all S-Bahn-Lines in the kanton of Zurich, all Tram lines in the city of Zürich and all bus lines, data has been gathered about which vehicles in which configurations are used on these lines. Then, the function selects one vehicle configuration from the configurations of the selected line. The selection is based on the current time of day, the day of the week and the expected "base utilisation" for that point in time. For the base utilisation, two simple curves have been defined, one for weekdays and one for weekends:
![Base utilisation chart](https://github.zhaw.ch/ServerlessBuddies/scad-laboratories/blob/6692cc451ad861b685867cf42223e31640e7ec53/lab05/documentation/base_utilisation.png "Base utilisation chart")

Additionally, the line type as provided by the ZVV / SBB GTFS data has to be provided in order to distinguish between lines of the same name but different type (i.e. the Zürich tram line "2" vs. the Winterthur bus line "2"). The cloud function supports both the line types used by the SBB (3-4 digits) and the ZVV (1-2 digits) dataset.

##### Usage
Example request:
```bash
curl -m 70 -X POST https://europe-west6-scadbuddy.cloudfunctions.net/GetVehicleConfiguration \
-H "Authorization: bearer $(gcloud auth print-identity-token)" \
-H "Content-Type: application/json" \
-d '{
    "LineName": "14",
    "LineType": 900,
    "BoardingTime": "2022-12-30T07:39:14+01:00"
}'
```

Response:
```json
{
   "lineName":"14",
   "lineType":900,
   "boardingTime":"2022-12-30T07:39:14+01:00",
   "vehicleConfiguration":{
      "name":"Flexity",
      "wagons":[
         {
            "wagonNumber":1,
            "acceptsPassengers":1,
            "isFirstClass":0,
            "isSecondClass":1,
            "isWheelchairAccessible":1,
            "canMoveToNextWagon":1,
            "canMoveToPreviousWagon":0
         },
         {
            "wagonNumber":2,
            "acceptsPassengers":1,
            "isFirstClass":0,
            "isSecondClass":1,
            "isWheelchairAccessible":1,
            "canMoveToNextWagon":1,
            "canMoveToPreviousWagon":1
         },
         {
            "wagonNumber":3,
            "acceptsPassengers":1,
            "isFirstClass":0,
            "isSecondClass":1,
            "isWheelchairAccessible":1,
            "canMoveToNextWagon":1,
            "canMoveToPreviousWagon":1
         },
         {
            "wagonNumber":4,
            "acceptsPassengers":1,
            "isFirstClass":0,
            "isSecondClass":1,
            "isWheelchairAccessible":1,
            "canMoveToNextWagon":1,
            "canMoveToPreviousWagon":1
         },
         {
            "wagonNumber":5,
            "acceptsPassengers":1,
            "isFirstClass":0,
            "isSecondClass":1,
            "isWheelchairAccessible":1,
            "canMoveToNextWagon":0,
            "canMoveToPreviousWagon":1
         }
      ]
   }
}
```

#### GetUtilisation
##### Function description
This second cloud function uses the vehicle configuration obtained from the first function and applies expected utilisation per wagon. A simple model is used to simulate utilisation: From the base utilisation curve shown above, the appropriate value for the date and time of the connection inquiry is taken. Around that value, an interval is formed (base utilisation ± 30%). The wagons at each end of the vehicle get assigned the lower bound of the utilisation interval, while the center of the vehicle receives the upper bound utilisation. The utilisation for wagons between ends and center are interpolated linearily. If the upper bound exceeds 100%, all wagons' utilisation is increased by half the "overflow", simulating that people move to other wagons when the center ones are full. The utilisation is capped between 0% and 100% per wagon.

##### Usage
Example request:
```bash
curl -m 70 -X POST https://europe-west6-scadbuddy.cloudfunctions.net/Utilisation \
-H "Content-Type: application/json" \
-d '{
    "LineName": "S14",
    "LineType": 100,
    "BoardingTime": "2022-12-30T07:39:14+01:00",
    "VehicleConfiguration": {
	"Name": "S-Bahn 1990 Einzeltraktion",
	"Wagons": [
	    {
		"WagonNumber": 1,
		"AcceptsPassengers": 0,
		"IsFirstClass": 0,
		"IsSecondClass": 0,
		"IsWheelchairAccessible": 0,
		"CanMoveToNextWagon": 0,
		"CanMoveToPreviousWagon": 0
	    },
	    {
		"WagonNumber": 2,
		"AcceptsPassengers": 1,
		"IsFirstClass": 0,
		"IsSecondClass": 1,
		"IsWheelchairAccessible": 1,
		"CanMoveToNextWagon": 1,
		"CanMoveToPreviousWagon": 0
	    },
	    {
		"WagonNumber": 3,
		"AcceptsPassengers": 1,
		"IsFirstClass": 1,
		"IsSecondClass": 1,
		"IsWheelchairAccessible": 0,
		"CanMoveToNextWagon": 1,
		"CanMoveToPreviousWagon": 1
	    },
	    {
		"WagonNumber": 4,
		"AcceptsPassengers": 1,
		"IsFirstClass": 0,
		"IsSecondClass": 1,
		"IsWheelchairAccessible": 0,
		"CanMoveToNextWagon": 0,
		"CanMoveToPreviousWagon": 1
            }
        ]
    }
}'
```

Response:
```json
{
   "wagonsWithUtilisation":[
      {
         "wagon":{
            "wagonNumber":1,
            "acceptsPassengers":0,
            "isFirstClass":0,
            "isSecondClass":0,
            "isWheelchairAccessible":0,
            "canMoveToNextWagon":0,
            "canMoveToPreviousWagon":0
         },
         "utilisation":0.15000000000000002
      },
      {
         "wagon":{
            "wagonNumber":2,
            "acceptsPassengers":1,
            "isFirstClass":0,
            "isSecondClass":1,
            "isWheelchairAccessible":1,
            "canMoveToNextWagon":1,
            "canMoveToPreviousWagon":0
         },
         "utilisation":0.45000000000000007
      },
      {
         "wagon":{
            "wagonNumber":3,
            "acceptsPassengers":1,
            "isFirstClass":1,
            "isSecondClass":1,
            "isWheelchairAccessible":0,
            "canMoveToNextWagon":1,
            "canMoveToPreviousWagon":1
         },
         "utilisation":0.7500000000000001
      },
      {
         "wagon":{
            "wagonNumber":4,
            "acceptsPassengers":1,
            "isFirstClass":0,
            "isSecondClass":1,
            "isWheelchairAccessible":0,
            "canMoveToNextWagon":0,
            "canMoveToPreviousWagon":1
         },
         "utilisation":0.45000000000000007
      }
   ]
}
```

## Reflection
