package main

import (
	"encoding/csv"
	"fmt"
	"log"
	"os"
	"strconv"
	"time"

	"gonum.org/v1/gonum/mat"
)

func main() {
	f, err := os.Open("tmp/ist/2022-12-12_istdaten.csv")
	if err != nil {
		log.Fatalln(err)
	}
	defer f.Close()

	r := csv.NewReader(f)
	r.Comma = ';'
	records, err := r.ReadAll()
	if err != nil {
		log.Fatalln(err)
	}

	var (
		stopLogX = make(map[string][]float64)
		stopLogY = make(map[string][]float64)
	)

	for i := range records {
		zusatzfahrt, _ := strconv.ParseBool(records[i][10])
		faelltAus, _ := strconv.ParseBool(records[i][11])
		durchfahrt, _ := strconv.ParseBool(records[i][20])
		if zusatzfahrt || faelltAus || durchfahrt {
			continue
		}

		abPrognoseStatus := records[i][19]
		if abPrognoseStatus != "REAL" {
			continue
		}

		var (
			stopId          = records[i][12]
			abfahrtszeit, _ = time.Parse("02.01.2006 15:04", records[i][17])
			abPrognose, _   = time.Parse("02.01.2006 15:04:05", records[i][18])
		)

		hour, min, _ := abfahrtszeit.Clock()
		delay := abPrognose.Sub(abfahrtszeit).Minutes()
		stopLogX[stopId] = append(stopLogX[stopId], float64(hour*60+min))
		stopLogY[stopId] = append(stopLogY[stopId], delay)
	}

	for k := range stopLogX {
		var (
			degree = 2

			a = Vandermonde(stopLogX[k], degree+1)
			b = mat.NewDense(len(stopLogY[k]), 1, stopLogY[k])
			c = mat.NewDense(degree+1, 1, nil)
		)

		var qr mat.QR
		qr.Factorize(a)

		const trans = false
		err := qr.SolveTo(c, trans, b)
		if err != nil {
			log.Fatalf("could not solve QR: %+v", err)
		}
		fmt.Printf("%.3f\n", mat.Formatted(c))
	}

}

func Vandermonde(a []float64, d int) *mat.Dense {
	x := mat.NewDense(len(a), d, nil)
	for i := range a {
		for j, p := 0, 1.0; j < d; j, p = j+1, p*a[i] {
			x.Set(i, j, p)
		}
	}
	return x
}
