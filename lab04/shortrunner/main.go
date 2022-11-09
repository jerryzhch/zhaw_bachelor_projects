package main

import (
	"encoding/json"
	"fmt"
	"html"
	"io/ioutil"
	"log"
	"net/http"
	"strings"
)

func main() {
	http.HandleFunc("/", func(w http.ResponseWriter, r *http.Request) {
		setCorsHeader(w)

		queryTerms := strings.Split(r.URL.Query().Get("query"), ",")

		responseItems := make([]ApiResponseItem, len(queryTerms))

		for i, query := range queryTerms {
			// Find best city for query
			url := fmt.Sprintf("https://www.meteoblue.com/de/server/search/query3?query=%s&itemsPerPage=1", html.EscapeString(strings.TrimSpace(query)))

			response, err := http.Get(url)
			if err != nil {
				w.WriteHeader(http.StatusInternalServerError)
				fmt.Fprint(w, "Error occurred when searching for locations.")
				continue
			}

			responseData, err := ioutil.ReadAll(response.Body)
			if err != nil {
				w.WriteHeader(http.StatusInternalServerError)
				fmt.Fprint(w, "Error occurred when searching for locations.")
				continue
			}

			var locationSearchResponse MeteoBlueSearchResponse
			json.Unmarshal(responseData, &locationSearchResponse)

			if len(locationSearchResponse.Results) == 0 {
				w.WriteHeader(http.StatusBadRequest)
				fmt.Fprintf(w, "No search results could be found for query %s.", html.EscapeString(locationSearchResponse.Query))
				continue
			}

			city := locationSearchResponse.Results[0]

			// Get current weather info
			url = fmt.Sprintf("http://my.meteoblue.com/packages/current?lat=%f&lon=%f&apikey=REDACTED_API_KEY", city.Latitude, city.Longitude)

			response, err = http.Get(url)
			if err != nil {
				w.WriteHeader(http.StatusInternalServerError)
				fmt.Fprintf(w, "Error occurred when getting current weather data of %s.", city.Name)
				continue
			}

			responseData, err = ioutil.ReadAll(response.Body)
			if err != nil {
				w.WriteHeader(http.StatusInternalServerError)
				fmt.Fprint(w, "Error occurred when searching for locations.")
				continue
			}

			var currentWeatherResponse MeteoBlueCurrentWeatherResponse
			json.Unmarshal(responseData, &currentWeatherResponse)

			responseItems[i] = ApiResponseItem{
				CityName:    city.Name,
				Latitude:    city.Latitude,
				Longitude:   city.Longitude,
				Elevation:   city.Elevation,
				Temperature: currentWeatherResponse.CurrentWeather.Temperature,
			}
		}

		apiResponse := ApiResponse{
			CurrentWeatherResults: responseItems,
		}

		w.WriteHeader(http.StatusOK)
		json.NewEncoder(w).Encode(apiResponse)
	})

	// Keeps application running
	log.Fatal(http.ListenAndServe(":8081", nil))
}

type MeteoBlueSearchResponse struct {
	Query        string              `json:"query"`
	CurrentPage  int                 `json:"currentPage"`
	ItemsPerPage int                 `json:"itemsPerPage"`
	Pages        int                 `json:"pages"`
	Count        int                 `json:"count"`
	OrderBy      string              `json:"orderBy"`
	Type         string              `json:"type"`
	Results      []MeteoBlueLocation `json:"results"`
}

type MeteoBlueLocation struct {
	Name       string   `json:"name"`
	Iso2       string   `json:"iso2"`
	Country    string   `json:"country"`
	Admin1     string   `json:"admin1"`
	Latitude   float64  `json:"lat"`
	Longitude  float64  `json:"lon"`
	Elevation  int      `json:"asl"`
	Timezone   string   `json:"timezone"`
	Population int      `json:"population"`
	Icao       string   `json:"icao"`
	Iata       string   `json:"iata"`
	Postcodes  []string `json:"postcodes"`
	Url        string   `json:"url"`
}

type MeteoBlueCurrentWeatherResponse struct {
	Metadata       MeteoBlueMetadata       `json:"metadata"`
	Units          MeteoBlueUnits          `json:"units"`
	CurrentWeather MeteoBlueCurrentWeather `json:"data_current"`
}

type MeteoBlueMetadata struct {
	Name                  string  `json:"name"`
	Latitude              float64 `json:"latitude"`
	Longitude             float64 `json:"longitude"`
	Elevation             int     `json:"height"`
	Timezone              string  `json:"timezone_abbreviation"`
	UtcTimeOffset         float64 `json:"utc_timeoffset"`
	ModelRunUtc           string  `json:"modelrun_utc"`
	ModelRunUpdateTimeUtc string  `json:"modelrun_updatetime_utc"`
}

type MeteoBlueUnits struct {
	TimeFormat  string `json:"time"`
	Temperature string `json:"temperature"`
	Windspeed   string `json:"windspeed"`
}

type MeteoBlueCurrentWeather struct {
	Pictocode         int     `json:"pictocode"`
	Time              string  `json:"time"`
	Temperature       float64 `json:"temperature"`
	IsDaylight        int     `json:"isdaylight"`
	Windspeed         float64 `json:"windspeed"`
	IsObservedData    int     `json:"isobserveddata"`
	ZenithAngle       float64 `json:"zenithangle"`
	PictocodeDetailed int     `json:"pictocode_detailed"`
	MetarId           string  `json:"metarid"`
}

type ApiResponse struct {
	CurrentWeatherResults []ApiResponseItem `json:"currentWeatherResults"`
}

type ApiResponseItem struct {
	CityName    string  `json:"cityName"`
	Latitude    float64 `json:"latitude"`
	Longitude   float64 `json:"longitude"`
	Elevation   int     `json:"elevation"`
	Temperature float64 `json:"temperature"`
}
