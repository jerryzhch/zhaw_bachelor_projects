package gtfs

import (
	"archive/zip"
	"fmt"
	"io"
	"log"
	"net/http"
	"os"
	"path/filepath"
	"strings"
	"sync"
	"time"

	"github.zhaw.ch/ServerlessBuddies/scad-laboratories/lab05/pkg/qcsv"
)

var (
	agencies      []Agency
	calendars     []Calendar
	calendarDates []CalendarDate
	feedInfos     []FeedInfo
	routes        []Route
	stops         []Stop
	stopTimes     []StopTime
	transfers     []Transfer
	trips         []Trip

	files = map[string]any{
		"agency.txt":         &agencies,
		"calendar.txt":       &calendars,
		"calendar_dates.txt": &calendarDates,
		"feed_info.txt":      &feedInfos,
		"routes.txt":         &routes,
		"stops.txt":          &stops,
		"stop_times.txt":     &stopTimes,
		"transfers.txt":      &transfers,
		"trips.txt":          &trips,
	}
)

func DownloadLatest() error {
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
	wg := sync.WaitGroup{}
	for fileName, target := range files {
		wg.Add(1)
		go UnmarshalFile(&wg, filepath.Join(path, fileName), target)
	}

	wg.Wait()
}

func UnmarshalFile(wg *sync.WaitGroup, path string, data any) {
	defer wg.Done()

	start := time.Now()

	n, err := qcsv.UnmarshalFile(path, data)
	if err != nil {
		log.Fatalln(err)
	}

	log.Printf("Loaded %d records from %s in %s\n", n, path, time.Since(start))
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

func FromTo(from string, to string) {
	var (
		f Stop
		t Stop
	)

	for _, s := range stops {
		if strings.Contains(s.Name, from) {
			f = s
			log.Printf("From %+v", s)
		}

		if strings.Contains(s.Name, to) {
			t = s
			log.Printf("To %+v", s)
		}

		if f.ID != "" && t.ID != "" {
			break
		}
	}
}
