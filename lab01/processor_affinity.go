package lab01

import (
	"fmt"
	"io/ioutil"
	"net/http"
)

func ProcessorAffinity(w http.ResponseWriter, r *http.Request) {
	cpuInfo, err := ioutil.ReadFile("/proc/cpuinfo")
	if err != nil {
		w.WriteHeader(http.StatusInternalServerError)
		fmt.Fprint(w, err)
		return
	}

	fmt.Fprint(w, string(cpuInfo))
}
