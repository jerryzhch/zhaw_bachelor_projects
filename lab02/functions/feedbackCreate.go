package functions

import (
	"context"
	"encoding/json"
	"log"
	"net/http"
	"time"

	"cloud.google.com/go/firestore"
)

var client *firestore.Client
var ctx context.Context

func init() {
	var err error
	ctx = context.Background()
	client, err = firestore.NewClient(ctx, "scadbuddy")
	if err != nil {
		log.Fatalf("Firestore: %v", err)
	}
}

func FeedbackCreate(w http.ResponseWriter, r *http.Request) {
	if r.Method != http.MethodPost {
		w.WriteHeader(http.StatusMethodNotAllowed)
		return
	}

	if r.Header.Get("Content-Type") != "application/json" {
		w.WriteHeader(http.StatusUnsupportedMediaType)
		return
	}

	var feedback Feedback
	err := json.NewDecoder(r.Body).Decode(&feedback)
	if err != nil {
		log.Println("failed to json decode request body:", err)
		w.WriteHeader(http.StatusBadRequest)
		return
	}

	feedback.CreateTime = time.Now()

	if err != nil {
		log.Fatalf("Failed adding feedback: %v", err)
		w.WriteHeader(http.StatusInternalServerError)
		return
	}

	w.WriteHeader(http.StatusCreated)
}
