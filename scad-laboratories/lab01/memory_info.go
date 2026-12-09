package lab01

import (
	"fmt"
	"io/ioutil"
	"net/http"
)

func MemoryInfo(w http.ResponseWriter, r *http.Request) {
	memInfo, err := ioutil.ReadFile("/proc/meminfo")
	if err != nil {
		w.WriteHeader(http.StatusInternalServerError)
		fmt.Fprint(w, err)
		return
	}

	fmt.Fprint(w, string(memInfo))
}
