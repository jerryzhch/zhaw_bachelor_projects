package main

import (
	"archive/zip"
	"fmt"
	"io"
	"log"
	"net/http"
	"os"
	"path/filepath"
	"strings"

	"github.zhaw.ch/ServerlessBuddies/scad-laboratories/lab05/pkg/gtfs"
	"github.zhaw.ch/ServerlessBuddies/scad-laboratories/lab05/pkg/qcsv"
)

func main() {
	err := downloadLatest()
	if err != nil {
		log.Fatalln(err)
	}
}

func downloadLatest() error {
	resp, err := http.Get("https://opentransportdata.swiss/de/dataset/timetable-2022-gtfs2020/permalink")
	if err != nil {
		return err
	}
	defer resp.Body.Close()

	f, err := os.CreateTemp("", "gtfs-static-*.zip")
	if err != nil {
		return err
	}
	defer f.Close()

	size, err := io.Copy(f, resp.Body)
	if err != nil {
		return err
	}

	log.Println("downloaded", size, "bytes")

	target := strings.TrimRight(f.Name(), ".zip")
	Unzip(f.Name(), target)

	UnmarshalFiles(target)

	return nil
}

func UnmarshalFiles(path string) {
	var err error

	var agencies []gtfs.Agency
	err = qcsv.UnmarshalFile(filepath.Join(path, "agency.txt"), &agencies)
	if err != nil {
		log.Fatalln(err)
	}
	log.Printf("Loaded %d agencies\n", len(agencies))

	var calendars []gtfs.Calendar
	err = qcsv.UnmarshalFile(filepath.Join(path, "calendar.txt"), &calendars)
	if err != nil {
		log.Fatalln(err)
	}
	log.Printf("Loaded %d calendars\n", len(calendars))

	var calendarDates []gtfs.CalendarDate
	err = qcsv.UnmarshalFile(filepath.Join(path, "calendar_dates.txt"), &calendarDates)
	if err != nil {
		log.Fatalln(err)
	}
	log.Printf("Loaded %d calendarDates\n", len(calendarDates))

	var feedInfos []gtfs.FeedInfo
	err = qcsv.UnmarshalFile(filepath.Join(path, "feed_info.txt"), &feedInfos)
	if err != nil {
		log.Fatalln(err)
	}
	log.Printf("Loaded %d feedInfos\n", len(feedInfos))

	var routes []gtfs.Route
	err = qcsv.UnmarshalFile(filepath.Join(path, "routes.txt"), &routes)
	if err != nil {
		log.Fatalln(err)
	}
	log.Printf("Loaded %d routes\n", len(routes))

	var stops []gtfs.Stop
	err = qcsv.UnmarshalFile(filepath.Join(path, "stops.txt"), &stops)
	if err != nil {
		log.Fatalln(err)
	}
	log.Printf("Loaded %d stops\n", len(stops))

	var stopTimes []gtfs.StopTime
	err = qcsv.UnmarshalFile(filepath.Join(path, "stop_times.txt"), &stopTimes)
	if err != nil {
		log.Fatalln(err)
	}
	log.Printf("Loaded %d stopTimes\n", len(stopTimes))

	var transfers []gtfs.Transfer
	err = qcsv.UnmarshalFile(filepath.Join(path, "transfers.txt"), &transfers)
	if err != nil {
		log.Fatalln(err)
	}
	log.Printf("Loaded %d transfers\n", len(transfers))

	var trips []gtfs.Trip
	err = qcsv.UnmarshalFile(filepath.Join(path, "trips.txt"), &trips)
	if err != nil {
		log.Fatalln(err)
	}
	log.Printf("Loaded %d trips\n", len(trips))
}

func Unzip(src, dest string) error {
	r, err := zip.OpenReader(src)
	if err != nil {
		return err
	}
	defer func() {
		if err := r.Close(); err != nil {
			panic(err)
		}
	}()

	os.MkdirAll(dest, 0755)

	// Closure to address file descriptors issue with all the deferred .Close() methods
	extractAndWriteFile := func(f *zip.File) error {
		rc, err := f.Open()
		if err != nil {
			return err
		}
		defer func() {
			if err := rc.Close(); err != nil {
				panic(err)
			}
		}()

		path := filepath.Join(dest, f.Name)

		// Check for ZipSlip (Directory traversal)
		if !strings.HasPrefix(path, filepath.Clean(dest)+string(os.PathSeparator)) {
			return fmt.Errorf("illegal file path: %s", path)
		}

		if f.FileInfo().IsDir() {
			os.MkdirAll(path, f.Mode())
		} else {
			os.MkdirAll(filepath.Dir(path), f.Mode())
			f, err := os.OpenFile(path, os.O_WRONLY|os.O_CREATE|os.O_TRUNC, f.Mode())
			if err != nil {
				return err
			}
			defer func() {
				if err := f.Close(); err != nil {
					panic(err)
				}
			}()

			_, err = io.Copy(f, rc)
			if err != nil {
				return err
			}
		}
		return nil
	}

	for _, f := range r.File {
		err := extractAndWriteFile(f)
		if err != nil {
			return err
		}
	}

	return nil
}
