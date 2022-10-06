package functions

import "time"

type Feedback struct {
	CreateTime time.Time `json:"createTime"`
	Name       string    `json:"name"`
	Text       string    `json:"text"`
}
