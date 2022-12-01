package vehicle_configuration

import (
	"encoding/json"
	"log"
	"net/http"

	"github.zhaw.ch/ServerlessBuddies/scad-laboratories/lab05/pkg/cors"
)

func main() {
	http.HandleFunc("/", func(w http.ResponseWriter, r *http.Request) {
		cors.SetCorsHeader(w)

		//TODO: Deserialze request, get possible configs by type/line, select config by time.
		var apiResponse = ""

		w.WriteHeader(http.StatusOK)
		json.NewEncoder(w).Encode(apiResponse)
	})

	// Keeps application running
	log.Fatal(http.ListenAndServe(":8081", nil))
}
