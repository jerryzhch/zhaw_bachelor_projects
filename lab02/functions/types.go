package functions

import "time"

type Feedback struct {
	CreateTime time.Time `json:"createTime"`
	Name       string    `json:"name"`
	Text       string    `json:"text"`
}

type FeedbackStats struct {
	Count    int64   `json:"count"`
	AvgWords float64 `json:"avgWords"`
	Rate     float64 `json:"rate"`
}
