package functions

import (
	"bufio"
	"encoding/json"
	"log"
	"net/http"
	"strings"

	"google.golang.org/api/iterator"
)

func FeedbackAnalytics(w http.ResponseWriter, r *http.Request) {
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

	var stats FeedbackStats
	var wordCounts []int
	var feedbackCountPerHour = make(map[string]int)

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

		var feedback Feedback
		err = doc.DataTo(&feedback)
		if err != nil {
			w.WriteHeader(http.StatusInternalServerError)
			return
		}

		stats.Count++

		feedbackCountPerHour[feedback.CreateTime.Format("2006-01-02T15")] += 1

		scanner := bufio.NewScanner(strings.NewReader(feedback.Text))
		scanner.Split(bufio.ScanWords)

		var count int
		for scanner.Scan() {
			count++
		}

		wordCounts = append(wordCounts, count)
	}

	// calculate average word count
	sum := 0
	for _, v := range wordCounts {
		sum += v
	}

	stats.AvgWords = float64(sum) / float64(len(wordCounts))

	sum = 0
	// calculate feedback throughput
	for _, v := range feedbackCountPerHour {
		sum += v
	}

	stats.Rate = float64(sum) / float64(len(feedbackCountPerHour))

	json.NewEncoder(w).Encode(stats)
}
