package functions

import (
	"encoding/base64"
	"os"
)

var auth string

func init() {
	username := os.Getenv("BASIC_AUTH_USERNAME")
	password := os.Getenv("BASIC_AUTH_PASSWORD")

	auth = "Basic " + base64.StdEncoding.EncodeToString([]byte(username+":"+password))
}
