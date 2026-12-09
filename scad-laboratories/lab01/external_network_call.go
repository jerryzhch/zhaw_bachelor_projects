package lab01

import (
	"fmt"
	"io"
	"net/http"
)

func ExternalNetworkCall(w http.ResponseWriter, r *http.Request) {
	url := r.URL.Query().Get("url")

	resp, err := http.Get(url)
	if err != nil {
		w.WriteHeader(http.StatusInternalServerError)
		fmt.Fprint(w, err)
		return
	}
	defer resp.Body.Close()

	body, err := io.ReadAll(resp.Body)
	if err != nil {
		w.WriteHeader(http.StatusInternalServerError)
		fmt.Fprint(w, err)
		return
	}

	w.Header().Add("Content-Type", resp.Header.Get("Content-Type"))
	fmt.Fprint(w, string(body))
}
