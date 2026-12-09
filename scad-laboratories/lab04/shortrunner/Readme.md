docker build -t weather-proxy .
docker run -p 8081:8081 -it weather-proxy

USAGE: GET http://localhost:8081/?query=Zürich,NewYork,Sydney

Response:
{
  "currentWeatherResults": [
    {
      "cityName": "Zürich",
      "latitude": 47.3667,
      "longitude": 8.55,
      "elevation": 429,
      "temperature": 5.8
    },
    {
      "cityName": "Newyork",
      "latitude": 56.25,
      "longitude": -5.28333,
      "elevation": 34,
      "temperature": 11.17
    },
    {
      "cityName": "Sydney",
      "latitude": -33.8679,
      "longitude": 151.207,
      "elevation": 58,
      "temperature": 17.08
    }
  ]
}
