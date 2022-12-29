package lab05

import (
	"bytes"
	_ "embed"
	"encoding/gob"
	"encoding/json"
	"log"
	"net/http"
	"os"
	"time"

	"github.com/GoogleCloudPlatform/functions-framework-go/functions"
)

//go:embed model.bin
var model []byte
var coefs map[string][]float64

func init() {
	if os.Getenv("FUNCTION_TARGET") != "Reliability" {
		return
	}

	if err := gob.NewDecoder(bytes.NewReader(model)).Decode(&coefs); err != nil {
		log.Fatalln(err)
	}

	functions.HTTP("Reliability", Reliability)
}

func Reliability(w http.ResponseWriter, r *http.Request) {
	log.Println("query param stop:", r.URL.Query().Get("stop"))
	log.Println("query param time:", r.URL.Query().Get("time"))

	stop := r.URL.Query().Get("stop")
	t, err := time.Parse(time.RFC3339, r.URL.Query().Get("time"))
	if err != nil {
		log.Println("could not parse query paramter time:", err)
		http.Error(w, "invalid query parameter time", http.StatusBadRequest)
		return
	}

	hour, min, _ := t.Clock()
	x := float64(hour*60 + min)

	var pred float64
	if c, ok := coefs[stop]; ok {
		pred = c[2]*x*c[2]*x + c[1]*x + c[0]
	} else {
		pred = 0
	}

	json.NewEncoder(w).Encode(pred)
}
