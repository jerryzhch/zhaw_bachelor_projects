package functions

import (
	"encoding/json"
	"log"
	"net/http"
	"time"
)

func FeedbackCreate(w http.ResponseWriter, r *http.Request) {
	setCorsHeader(w)
	if r.Method == http.MethodOptions {
		w.WriteHeader(http.StatusOK)
		return
	}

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

	_, _, err = client.Collection("feedbacks").Add(ctx, feedback)
	if err != nil {
		log.Fatalf("Failed adding feedback: %v", err)
		w.WriteHeader(http.StatusInternalServerError)
		return
	}

	w.WriteHeader(http.StatusCreated)
}
