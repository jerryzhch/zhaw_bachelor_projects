package main

import (
	"flag"
	"log"

	"github.zhaw.ch/ServerlessBuddies/scad-laboratories/lab05/pkg/gtfs"
)

func main() {
	err := gtfs.DownloadLatest()
	if err != nil {
		log.Fatalln(err)
	}

	gtfs.BuildTimetable()

	from := flag.String("from", "", "from stop name")
	to := flag.String("to", "", "to stop name")
	flag.Parse()

	gtfs.FromTo(*from, *to)
}
