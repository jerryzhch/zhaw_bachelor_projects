package main

import (
	"encoding/csv"
	"encoding/gob"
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
		stopPred = make(map[string][]float64)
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
		stopPred[k] = polyfit(stopLogX[k], stopLogY[k])
	}

	model, err := os.Create("tmp/ist/model.bin")
	if err != nil {
		log.Fatalln(err)
	}
	defer model.Close()

	if err := gob.NewEncoder(model).Encode(stopPred); err != nil {
		log.Fatalln(err)
	}
}

func polyfit(x []float64, y []float64) []float64 {
	if len(x) < 5 || len(y) < 5 {
		return nil
	}

	var (
		degree = 2

		a = vandermonde(x, degree+1)
		b = mat.NewDense(len(y), 1, y)
		c = mat.NewDense(degree+1, 1, nil)
	)

	var qr mat.QR
	qr.Factorize(a)

	const trans = false
	err := qr.SolveTo(c, trans, b)
	if err != nil {
		log.Fatalf("could not solve QR: %+v", err)
	}

	return c.RawMatrix().Data
}

func vandermonde(a []float64, d int) *mat.Dense {
	x := mat.NewDense(len(a), d, nil)
	for i := range a {
		for j, p := 0, 1.0; j < d; j, p = j+1, p*a[i] {
			x.Set(i, j, p)
		}
	}
	return x
}
