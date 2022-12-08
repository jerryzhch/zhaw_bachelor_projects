package main

import (
	"log"

	"github.zhaw.ch/ServerlessBuddies/scad-laboratories/lab05/pkg/gtfs"
)

func main() {
	m := gtfs.NewManager()
	err := m.Migrate()
	if err != nil {
		log.Fatalln("an unexpected error occurred on database migration:", err)
	}

	err = m.Open()
	if err != nil {
		log.Fatalln("an unexpected error occurred on opening the gtfs database:", err)
	}
	defer m.Close()

	// err = m.DownloadLatestData()
	// if err != nil {
	// 	log.Fatalln(err)
	// }

	// err = m.LoadDatabase()
	// if err != nil {
	// 	log.Fatalln(err)
	// }

	// from := flag.String("from", "", "from stop name")
	// to := flag.String("to", "", "to stop name")
	// flag.Parse()

	// gtfs.FromTo(*from, *to)

	m.UnmarshalFiles()
	m.Analyze()
}
