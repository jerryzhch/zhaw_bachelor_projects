package gtfs

import (
	"archive/zip"
	"encoding/gob"
	"fmt"
	"io"
	"log"
	"net/http"
	"os"
	"path/filepath"
	"sort"
	"strings"
	"sync"
	"time"

	"github.com/cheggaaa/pb/v3"
	_ "github.com/mattn/go-sqlite3"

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

func BuildTimetable() {
	var (
		stopTimesIndex    = make(map[string][]StopTime)
		tripIndex         = make(map[string]Trip)
		calendarIndex     = make(map[string]Calendar)
		calendarDateIndex = make(map[string]CalendarDate)
		//stopTimeTableIndex = make(map[string][]StopTimeTableEntry)
	)

	for _, st := range stopTimes {
		stopTimesIndex[st.StopId] = append(stopTimesIndex[st.StopId], st)
	}

	for _, trip := range trips {
		tripIndex[trip.ID] = trip
	}

	for _, c := range calendars {
		calendarIndex[c.ServiceId] = c
	}

	for _, c := range calendarDates {
		calendarDateIndex[c.ServiceId] = c
	}

	bar := pb.StartNew(len(stops))
	for _, stop := range stops {
		if sts, ok := stopTimesIndex[stop.ID]; ok {
			var stopTimeTableEntries []StopTimeTableEntry
			for _, st := range sts {
				trip := tripIndex[st.TripId]
				if c, ok := calendarIndex[trip.ServiceId]; ok {
					start, err := time.Parse("20060102", c.StartDate)
					if err != nil {
						log.Println(err)
						continue
					}

					end, err := time.Parse("20060102", c.EndDate)
					if err != nil {
						log.Println(err)
						continue
					}
					arr := st.ArrivalTime
					arr = strings.Replace(arr, ":", "h", 1)
					arr = strings.Replace(arr, ":", "m", 1)
					arr = arr + "s"

					dep := st.DepartureTime
					dep = strings.Replace(dep, ":", "h", 1)
					dep = strings.Replace(dep, ":", "m", 1)
					dep = dep + "s"

					arr2, err := time.ParseDuration(arr)
					if err != nil {
						log.Println(err)
						continue
					}

					dep2, err := time.ParseDuration(dep)
					if err != nil {
						log.Println(err)
						continue
					}

					for start.Before(end) {
						if (c.Monday == "1" && start.Weekday() == time.Monday) ||
							(c.Tuesday == "1" && start.Weekday() == time.Tuesday) ||
							(c.Wednesday == "1" && start.Weekday() == time.Wednesday) ||
							(c.Thursday == "1" && start.Weekday() == time.Thursday) ||
							(c.Friday == "1" && start.Weekday() == time.Friday) ||
							(c.Saturday == "1" && start.Weekday() == time.Saturday) ||
							(c.Sunday == "1" && start.Weekday() == time.Sunday) {
							stopTimeTableEntries = append(stopTimeTableEntries, StopTimeTableEntry{
								StopId:        st.StopId,
								TripId:        st.TripId,
								ArrivalTime:   start.Add(arr2),
								DepartureTime: start.Add(dep2),
							})
						}
						start = start.AddDate(0, 0, 1)
					}
				}
			}

			sort.Slice(stopTimeTableEntries, func(i, j int) bool {
				return stopTimeTableEntries[i].DepartureTime.Before(stopTimeTableEntries[j].DepartureTime)
			})

			os.MkdirAll("timetable", os.ModePerm)
			f, err := os.Create("timetable/" + stop.ID + ".bin")
			if err != nil {
				log.Fatalln(err)
			}
			encoder := gob.NewEncoder(f)
			err = encoder.Encode(stopTimeTableEntries)
			if err != nil {
				log.Fatalln(err)
			}
			f.Close()
		}

		bar.Increment()
	}
	bar.Finish()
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

	// start := time.Now()
	// stte := stopTimeTableIndex[f.ID]
	// startIndex := binarySearchNextStopTime(stte)
	// if startIndex < 0 {
	// 	log.Println("keine verbindung gefunden")
	// 	return
	// }

	// var nextRides []StopTimeTableEntry
	// for i := startIndex; i < len(stte) && i < startIndex+10; i++ {
	// 	nextRides = append(nextRides, stte[i])
	// }

	// for _, stte := range nextRides {
	// 	fmt.Printf("%+v\n", stte)
	// }

	// fmt.Println("Lookup hat", time.Since(start), "gedauert")
}

func binarySearchNextStopTime(haystack []StopTimeTableEntry) int {
	var (
		low  = 0
		high = len(haystack) - 1
		now  = time.Now()
	)

	for low <= high {
		median := (low + high) / 2

		if (median == 0 && haystack[median].DepartureTime.After(now)) ||
			(median > 0 && haystack[median].DepartureTime.After(now) && haystack[median-1].DepartureTime.Before(now)) {
			return median
		} else if haystack[median].DepartureTime.Before(now) {
			low = median + 1
		} else {
			high = median - 1
		}
	}

	return -1
}
