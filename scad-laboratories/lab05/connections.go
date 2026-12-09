package lab05

import (
	"encoding/json"
	"net/http"
	"net/url"
	"os"

	"github.com/GoogleCloudPlatform/functions-framework-go/functions"
	"github.zhaw.ch/ServerlessBuddies/scad-laboratories/lab05/pkg/gtfs"
)

var m *gtfs.Manager

func init() {
	if os.Getenv("FUNCTION_TARGET") != "Connections" {
		return
	}

	m = gtfs.NewManager()
	m.RestoreState()
	m.BuildIndex()

	functions.HTTP("Connections", Connections)
}

func Connections(w http.ResponseWriter, r *http.Request) {
	von := r.URL.Query().Get("von")
	bis := r.URL.Query().Get("bis")

	von, _ = url.QueryUnescape(von)
	bis, _ = url.QueryUnescape(bis)
	// zeit := r.URL.Query().Get("abfahrtszeit")

	c := m.PlanTrip(von, bis)
	json.NewEncoder(w).Encode(c)
}
