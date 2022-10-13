package functions

import (
	"encoding/json"
	"log"
	"net/http"

	"google.golang.org/api/iterator"
)

func FeedbackList(w http.ResponseWriter, r *http.Request) {
	setCorsHeader(w)
	if r.Method == http.MethodOptions {
		w.WriteHeader(http.StatusOK)
		return
	}

	if r.Header.Get("authorization") == "" || r.Header.Get("authorization") != auth {
		w.Header().Set("WWW-Authenticate", `Basic realm="restricted", charset="UTF-8"`)
		http.Error(w, "Unauthorized", http.StatusUnauthorized)
		return
	}

	if r.Method != http.MethodGet {
		w.WriteHeader(http.StatusMethodNotAllowed)
		return
	}

	var feedbacks []map[string]interface{}
	iter := client.Collection("feedbacks").Documents(ctx)
	for {
		doc, err := iter.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			w.WriteHeader(http.StatusInternalServerError)
			log.Fatalf("Failed to iterate: %v", err)
			return
		}

		feedbacks = append(feedbacks, doc.Data())
	}

	json.NewEncoder(w).Encode(feedbacks)
}
