# Lab 5: Smart and sustainable Connection Inquiry System (CIS)
Authors: Jeremiah Agboola (agboojer), Jason Egger (eggerja1), Severin Zahler (zahlesev)

## Teaser-Flyer
![Teaser-Flyer](https://github.zhaw.ch/ServerlessBuddies/scad-laboratories/blob/a2327e4d95f50ca1686b5b9dfb7f5fd99959acfc/lab05/documentation/flyer.png "Teaser-Flyer")
[PDF Version](https://github.zhaw.ch/ServerlessBuddies/scad-laboratories/blob/main/lab05/clever-cis_flyer.pdf)

## Pitch-Video
[Link to ZHAW Sharepoint](https://zhaw.sharepoint.com/:v:/r/sites/SCADTeam/Freigegebene%20Dokumente/General/clever-cis_pitch.mkv?csf=1&web=1&e=zyuqJc)

## Architecture
![Architecture Diagram](https://github.zhaw.ch/ServerlessBuddies/scad-laboratories/blob/3c5e0265b2be6cc6a30688a3fa581f78bd67aa80/lab05/documentation/architecture.png "Architecture Diagram")

## Realization
### Sustainability (Non-Functional Characteristic)
Throughout the project, decisions were made in order to optimize the sustainability of Clever CIS.

- Compute Efficiency: The Go language, environment, data and file types are used for their renowned efficiency. For training the reliability model, Python was abandoned in favor of Go. Furthermore, a lot of thought and effort was put into how all parts of the application can be made as efficient as possible. Data structures and algorithms were chosen based on their memory and runtime efficiency. Steps to include further improvements have been taken, albeit not yet brough to completion, such as usage of the Redis Stack Server and a relational database (cf. below).
- Energy efficiency: The runtime-extensive tasks of preprocessing the GTFS data and training of the reliability model are completely decoupled from the inquiry system. This allows to run these tasks at any time, such as that the execution time can be chosen based on the current energy situation, i.e. running it at a point in time, where excess energy is available, or green energy is produced in larger quantities.
- Greenness: All cloud functions are deployed on the eu-west6 GCloud servers, located in Switzerland. This deployment location is labelled as sustainable by Google. Furthermore, network-based energy usage is reduced, as most customers of this CIS will be also located in Switzerland.
- Consumption reduction: Google Cloud Functions scale to zero and use up no energy when not in use. A similar principle will be possible once the Redis Stack Server is in operation.

### Connections
#### Function description
The "Connections" cloud function forms the core of the CIS: Given a start and end location, the function finds the shortest routes (shortest travel times) and then enriches the found connections with information about reliability and utilisation. The schedule data is preprocessed in two ways:
- A graph is built which is used to efficiently look up the shortest routes. The graph consists of two levels, where in the first level it is determined, which stops are directly connected to each other, and in the second level routes with transfers are modelled.
- For every stop a timetable is built which lists all departure time per stop. This is used to find multiple connections from a given starting point.

A dump of the project files including the pre-processed data can be downloaded here: [Link to ZHAW Sharepoint](https://zhaw.sharepoint.com/:u:/r/sites/SCADTeam/Freigegebene%20Dokumente/General/lab05-with-tmp-data.tar.gz?csf=1&web=1&e=9oSeY8)

The next couple connections after the current time are shown.

At the current time, the preprocessed data is generated offline and stored as binary files, in a format which is optimized for memory usage and access speed (GOBs, GO-Binaries). However, a lot of work has already been put into moving to more sustainable storage solutions. Most notably, a next iteration will be using the Redis Stack Server to store the generated Graph. That way, we will profit from further optimized memory usage and an in-built cache. Furthermore, given the fast startup times of Redis Stack Server, it would be possible to completely shut down the server when not in use, and start it up only when inquiries arrive.

Additionally, the timetable data shall be moved to a relational database, i.e. MariaDB, which will offer the possibility to index the entries by date and time, leading to very efficient lookups.

#### Usage
> Note: Due to time constraints we were not yet able to deploy this function to the cloud.

Example request:
```bash
curl -G 'https://europe-west6-scadbuddy.cloudfunctions.net/Connections' \
-d 'von=Winterthur,%20Oberseen' \
-d 'bis=Winterthur,%20Eishalle'
```

Response:
```json
[
   {
      "line_type":700,
      "line_name":"3",
      "departure_time":"2022-12-31T10:46:00+01:00",
      "arrival_time":"2022-12-31T10:55:00+01:00",
      "estimated_reliability":2.4819430409889587,
      "usability":{
         "wagonsWithUtilisation":[
            {
               "wagon":{
                  "wagonNumber":1,
                  "acceptsPassengers":1,
                  "isFirstClass":0,
                  "isSecondClass":1,
                  "isWheelchairAccessible":1,
                  "canMoveToNextWagon":1,
                  "canMoveToPreviousWagon":0
               },
               "utilisation":0
            },
            {
               "wagon":{
                  "wagonNumber":2,
                  "acceptsPassengers":1,
                  "isFirstClass":0,
                  "isSecondClass":1,
                  "isWheelchairAccessible":1,
                  "canMoveToNextWagon":0,
                  "canMoveToPreviousWagon":1
               },
               "utilisation":0.5999999999999999
            }
         ]
      }
   },
   {
      "line_type":700,
      "line_name":"3",
      "departure_time":"2022-12-31T10:46:00+01:00",
      "arrival_time":"2022-12-31T10:55:00+01:00",
      "estimated_reliability":2.4819430409889587,
      "usability":{
         "wagonsWithUtilisation":[
            {
               "wagon":{
                  "wagonNumber":1,
                  "acceptsPassengers":1,
                  "isFirstClass":0,
                  "isSecondClass":1,
                  "isWheelchairAccessible":1,
                  "canMoveToNextWagon":1,
                  "canMoveToPreviousWagon":0
               },
               "utilisation":0
            },
            {
               "wagon":{
                  "wagonNumber":2,
                  "acceptsPassengers":1,
                  "isFirstClass":0,
                  "isSecondClass":1,
                  "isWheelchairAccessible":1,
                  "canMoveToNextWagon":0,
                  "canMoveToPreviousWagon":1
               },
               "utilisation":0.5999999999999999
            }
         ]
      }
   },
   {
      "line_type":700,
      "line_name":"3",
      "departure_time":"2022-12-31T10:56:00+01:00",
      "arrival_time":"2022-12-31T11:05:00+01:00",
      "estimated_reliability":2.5063227745900725,
      "usability":{
         "wagonsWithUtilisation":[
            {
               "wagon":{
                  "wagonNumber":1,
                  "acceptsPassengers":1,
                  "isFirstClass":0,
                  "isSecondClass":1,
                  "isWheelchairAccessible":1,
                  "canMoveToNextWagon":1,
                  "canMoveToPreviousWagon":0
               },
               "utilisation":0
            },
            {
               "wagon":{
                  "wagonNumber":2,
                  "acceptsPassengers":1,
                  "isFirstClass":0,
                  "isSecondClass":1,
                  "isWheelchairAccessible":1,
                  "canMoveToNextWagon":0,
                  "canMoveToPreviousWagon":1
               },
               "utilisation":0.5999999999999999
            }
         ]
      }
   },
   {
      "line_type":700,
      "line_name":"3",
      "departure_time":"2022-12-31T10:56:00+01:00",
      "arrival_time":"2022-12-31T11:05:00+01:00",
      "estimated_reliability":2.5063227745900725,
      "usability":{
         "wagonsWithUtilisation":[
            {
               "wagon":{
                  "wagonNumber":1,
                  "acceptsPassengers":1,
                  "isFirstClass":0,
                  "isSecondClass":1,
                  "isWheelchairAccessible":1,
                  "canMoveToNextWagon":1,
                  "canMoveToPreviousWagon":0
               },
               "utilisation":0
            },
            {
               "wagon":{
                  "wagonNumber":2,
                  "acceptsPassengers":1,
                  "isFirstClass":0,
                  "isSecondClass":1,
                  "isWheelchairAccessible":1,
                  "canMoveToNextWagon":0,
                  "canMoveToPreviousWagon":1
               },
               "utilisation":0.5999999999999999
            }
         ]
      }
   },
   {
      "line_type":700,
      "line_name":"3",
      "departure_time":"2022-12-31T11:06:00+01:00",
      "arrival_time":"2022-12-31T11:15:00+01:00",
      "estimated_reliability":2.5307025086312755,
      "usability":{
         "wagonsWithUtilisation":[
            {
               "wagon":{
                  "wagonNumber":1,
                  "acceptsPassengers":1,
                  "isFirstClass":0,
                  "isSecondClass":1,
                  "isWheelchairAccessible":1,
                  "canMoveToNextWagon":0,
                  "canMoveToPreviousWagon":0
               },
               "utilisation":0
            }
         ]
      }
   },
   {
      "line_type":700,
      "line_name":"3",
      "departure_time":"2022-12-31T11:06:00+01:00",
      "arrival_time":"2022-12-31T11:15:00+01:00",
      "estimated_reliability":2.5307025086312755,
      "usability":{
         "wagonsWithUtilisation":[
            {
               "wagon":{
                  "wagonNumber":1,
                  "acceptsPassengers":1,
                  "isFirstClass":0,
                  "isSecondClass":1,
                  "isWheelchairAccessible":1,
                  "canMoveToNextWagon":0,
                  "canMoveToPreviousWagon":0
               },
               "utilisation":0
            }
         ]
      }
   },
   {
      "line_type":700,
      "line_name":"3",
      "departure_time":"2022-12-31T11:16:00+01:00",
      "arrival_time":"2022-12-31T11:25:00+01:00",
      "estimated_reliability":2.555082243112567,
      "usability":{
         "wagonsWithUtilisation":[
            {
               "wagon":{
                  "wagonNumber":1,
                  "acceptsPassengers":1,
                  "isFirstClass":0,
                  "isSecondClass":1,
                  "isWheelchairAccessible":1,
                  "canMoveToNextWagon":0,
                  "canMoveToPreviousWagon":0
               },
               "utilisation":0
            }
         ]
      }
   },
   {
      "line_type":700,
      "line_name":"3",
      "departure_time":"2022-12-31T11:16:00+01:00",
      "arrival_time":"2022-12-31T11:25:00+01:00",
      "estimated_reliability":2.555082243112567,
      "usability":{
         "wagonsWithUtilisation":[
            {
               "wagon":{
                  "wagonNumber":1,
                  "acceptsPassengers":1,
                  "isFirstClass":0,
                  "isSecondClass":1,
                  "isWheelchairAccessible":1,
                  "canMoveToNextWagon":0,
                  "canMoveToPreviousWagon":0
               },
               "utilisation":0
            }
         ]
      }
   },
   {
      "line_type":700,
      "line_name":"3",
      "departure_time":"2022-12-31T11:26:00+01:00",
      "arrival_time":"2022-12-31T11:35:00+01:00",
      "estimated_reliability":2.5794619780339474,
      "usability":{
         "wagonsWithUtilisation":[
            {
               "wagon":{
                  "wagonNumber":1,
                  "acceptsPassengers":1,
                  "isFirstClass":0,
                  "isSecondClass":1,
                  "isWheelchairAccessible":1,
                  "canMoveToNextWagon":0,
                  "canMoveToPreviousWagon":0
               },
               "utilisation":0
            }
         ]
      }
   },
   {
      "line_type":700,
      "line_name":"3",
      "departure_time":"2022-12-31T11:26:00+01:00",
      "arrival_time":"2022-12-31T11:35:00+01:00",
      "estimated_reliability":2.5794619780339474,
      "usability":{
         "wagonsWithUtilisation":[
            {
               "wagon":{
                  "wagonNumber":1,
                  "acceptsPassengers":1,
                  "isFirstClass":0,
                  "isSecondClass":1,
                  "isWheelchairAccessible":1,
                  "canMoveToNextWagon":0,
                  "canMoveToPreviousWagon":0
               },
               "utilisation":0
            }
         ]
      }
   }
]
```

### Reliability (Functional Characteristic)
#### Function description
The reliability function predicts, how many minutes the vehicle will have at the start of the planned trip. This can help to decide between different routes, when one is clearly more reliable than another option.
For this, a machine learning approach was chosen: The historic data is analyzed for delays, and at which stop and at which time the delays occurred. This raw data is used to train a polynomial regression model (using the Vandermonde method). The resulting model is saved as binary file. The model is generated offline.

While only the stop and the departure time are considered in the model, the various different lines resp. trips are implicitly contained in the model through their typically distinct departure times.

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

For the chosen vehicle, additional data such as wheelchair accessability, wagon type (1st/2nd class or locomotive) is provided.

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

### Frontend
> Note: Due to time constraints we were not yet able to finish the development of the frontend far enough to demonstrate the application from the user's perspective.

The Frontend is a React App built using Framework7. 

Screenshot of the current stage of the frontend:
![Clever CIS Frontend](https://github.zhaw.ch/ServerlessBuddies/scad-laboratories/blob/70917c89f0b1d31136751169c37e804489f9fc4e/lab05/documentation/frontend.png "Clever CIS Frontend")

## Self-Reflection
During this project, we were mainly limited by the time frame, to bring all our approaches and ideas to fruition. Especially development and optimization of the connection graph required a very long time, but were nevertheless prioritized for the sustainability benefits. A lot of experimentation was done during the entire project, and multiple approaches were abandoned in favor of better solutions. We had high ambitions of developing an advanced solution and did not want to switch to simpler or worse solutions in order to speed up progress. That sentiment slowed us down on our path of reaching a complete and working application by the end of the project. As we only had a team of three people and were kept very busy by paid work and other demanding modules, the available temporal resources were constrained further. Nevertheless we are content with the technical challenges we were able to solve already, and have a clear vision of which steps would still be required to finish a first proper version of the project.
