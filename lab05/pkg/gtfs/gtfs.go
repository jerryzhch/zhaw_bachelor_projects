package gtfs

import (
	"database/sql"
	"encoding/gob"
	"io"
	"log"
	"net/http"
	"os"
	"path/filepath"
	"sort"
	"strconv"
	"strings"
	"sync"
	"time"

	"github.com/cheggaaa/pb"
	"github.com/dominikbraun/graph"
	_ "github.com/go-sql-driver/mysql"

	"github.zhaw.ch/ServerlessBuddies/scad-laboratories/lab05/pkg/qcsv"
	"github.zhaw.ch/ServerlessBuddies/scad-laboratories/lab05/pkg/util"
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

const (
	tmpFolder  = "tmp"
	gtfsFolder = tmpFolder + "/gtfs-static"

	downloadUrl = "https://opentransportdata.swiss/de/dataset/timetable-2022-gtfs2020/permalink"
)

type Manager struct {
	db *sql.DB
}

func NewManager() *Manager {
	return &Manager{}
}

func (m *Manager) Migrate() error {
	// read sql script
	init, err := os.ReadFile("init.sql")
	if err != nil {
		return err
	}

	// open database connection with multi statements allowed for migration scripts
	db, err := sql.Open("mysql", "root:sm0K6U0QDICAj09kWlx7@tcp(EARTH.local:3306)/?multiStatements=true")
	if err != nil {
		return err
	}
	defer db.Close()

	// execute init script
	_, err = db.Exec(string(init))
	if err != nil {
		return err
	}

	return nil
}

func (m *Manager) Open() error {
	db, err := sql.Open("mysql", "root:sm0K6U0QDICAj09kWlx7@tcp(EARTH.local:3306)/")
	if err != nil {
		return err
	}
	m.db = db
	return nil
}

func (m *Manager) Close() error {
	if m.db != nil {
		return m.db.Close()
	}
	return nil
}

func (m *Manager) DownloadLatestData() error {
	if _, err := os.Stat(gtfsFolder); err == nil {
		log.Printf("Skipping download of latest data because directory %s already exists\n", gtfsFolder)
		return nil
	}

	resp, err := http.Get(downloadUrl)
	if err != nil {
		return err
	}
	defer resp.Body.Close()

	err = os.MkdirAll(tmpFolder, os.ModePerm)
	if err != nil {
		return err
	}

	f, err := os.Create(gtfsFolder + ".zip")
	if err != nil {
		return err
	}
	defer f.Close()

	n, err := io.Copy(f, resp.Body)
	if err != nil {
		return err
	}

	log.Printf("manager: downloaded %d bytes from %s\n", n, downloadUrl)

	return util.Unzip(f.Name(), gtfsFolder)
}

func (m *Manager) LoadDatabase() error {
	m.streamFilesToDatabase(gtfsFolder)
	return nil
}

func (m *Manager) streamFilesToDatabase(path string) {
	wg := sync.WaitGroup{}
	wg.Add(9)
	go streamToDb(&wg, filepath.Join(path, "agency.txt"), m.insertAgencies, 100_000)
	go streamToDb(&wg, filepath.Join(path, "calendar.txt"), m.insertCalendars, 100_000)
	go streamToDb(&wg, filepath.Join(path, "calendar_dates.txt"), m.insertCalendarDates, 100_000)
	go streamToDb(&wg, filepath.Join(path, "feed_info.txt"), m.insertFeedinfos, 100_000)
	go streamToDb(&wg, filepath.Join(path, "routes.txt"), m.insertRoutes, 100_000)
	go streamToDb(&wg, filepath.Join(path, "stops.txt"), m.insertStops, 100_000)
	go streamToDb(&wg, filepath.Join(path, "stop_times.txt"), m.insertStopTimes, 100_000)
	go streamToDb(&wg, filepath.Join(path, "transfers.txt"), m.insertTransfers, 100_000)
	go streamToDb(&wg, filepath.Join(path, "trips.txt"), m.insertTrips, 100_000)

	wg.Wait()
}

func chunker[T any](t chan T, c chan []T, size int) {
	var tmp []T
	for st := range t {
		tmp = append(tmp, st)
		if len(tmp) >= size {
			c <- tmp
			tmp = make([]T, 0)
		}
	}

	c <- tmp
	close(c)
}

func inserter[T any](wg *sync.WaitGroup, t chan []T, calle func([]T) error) {
	defer wg.Done()
	for st := range t {
		err := calle(st)
		if err != nil {
			log.Fatalln(err)
		}
	}
}

func streamToDb[T any](wg *sync.WaitGroup, path string, calle func([]T) error, chunkSize int) {
	defer wg.Done()

	start := time.Now()

	t := make(chan T, 1000)
	c := make(chan []T, 1)

	inserterWg := &sync.WaitGroup{}
	for i := 0; i < 20; i++ {
		inserterWg.Add(1)
		go inserter(inserterWg, c, calle)
	}
	go chunker(t, c, chunkSize)

	var a T
	n, err := qcsv.UnmarshalFileStream(path, &a, func(a0 *T) error {
		t <- *a0
		return nil
	})

	close(t)

	inserterWg.Wait()

	if err != nil {
		log.Fatalln(err)
	}

	log.Printf("Loaded %d records from %s in %s\n", n, path, time.Since(start))
}

func (m *Manager) UnmarshalFiles() {
	wg := sync.WaitGroup{}
	for fileName, target := range files {
		wg.Add(1)
		go UnmarshalFile(&wg, filepath.Join(gtfsFolder, fileName), target)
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

func (m *Manager) Analyze() {
	var (
		stopIndexByName     = make(map[string][]*Stop)
		stopIndexById       = make(map[string]*Stop)
		stopTimeIndexByTrip = make(map[string][]*StopTime)
		stopTimeIndexByStop = make(map[string][]*StopTime)
		//nextStopsIndex      = make(map[string][]string)
	)

	for i := range stops {
		stopIndexByName[stops[i].Name] = append(stopIndexByName[stops[i].Name], &stops[i])
		stopIndexById[stops[i].ID] = &stops[i]
	}

	for i := range stopTimes {
		stopTimeIndexByTrip[stopTimes[i].TripId] = append(stopTimeIndexByTrip[stopTimes[i].TripId], &stopTimes[i])
		stopTimeIndexByStop[stopTimes[i].StopId] = append(stopTimeIndexByStop[stopTimes[i].StopId], &stopTimes[i])
	}

	for _, v := range stopTimeIndexByTrip {
		sort.Slice(v, func(i, j int) bool {
			seq0, _ := strconv.Atoi(v[i].StopSequence)
			seq1, _ := strconv.Atoi(v[j].StopSequence)
			return seq0 < seq1
		})
	}

	for _, v := range stopTimeIndexByStop {
		sort.Slice(v, func(i, j int) bool {
			dep0, _ := parseTime(v[i].DepartureTime)
			dep1, _ := parseTime(v[j].DepartureTime)
			return dep0 < dep1
		})
	}

	g := graph.New(graph.StringHash, graph.Weighted())
	for _, s := range stops {
		g.AddVertex(s.ID)
	}

	for _, sts := range stopTimeIndexByTrip {
		for i, st := range sts {
			if i+1 >= len(sts) {
				continue
			}

			parsedDep, err := parseTime(st.DepartureTime)
			if err != nil {
				log.Println(err)
				continue
			}

			parsedArr, err := parseTime(sts[i+1].ArrivalTime)
			if err != nil {
				log.Println(err)
				continue
			}

			diff := parsedArr - parsedDep

			g.AddEdge(st.StopId, sts[i+1].StopId, graph.EdgeWeight(int(diff.Seconds())))
		}
	}

	for _, t := range transfers {
		if t.TransferType == "2" {
			min, err := strconv.Atoi(t.MinTransferTime)
			if err != nil {
				continue
			}

			g.AddEdge(t.FromStopId, t.ToStopId, graph.EdgeWeight(min))
		}
	}

	var (
		from = "Winterthur, Oberseen"
		to   = "Zürich, Technopark"

		stopFrom *Stop
		stopTo   *Stop
	)

	stopFrom = stopIndexByName[from][0]
	stopTo = stopIndexByName[to][0]

	path, err := graph.ShortestPath(g, stopFrom.ID, stopTo.ID)
	if err != nil {
		log.Fatalln(err)
	}

	for _, id := range path {
		s := stopIndexById[id]
		log.Println(s.ID, s.Name)
	}

	stopTimes := stopTimeIndexByStop[path[0]]
	now := time.Now()
	year, month, day := now.Date()
	begin := time.Date(year, month, day, 0, 0, 0, 0, now.Location())

	c := 0
	for _, st := range stopTimes {
		dep, _ := parseTime(st.DepartureTime)
		if begin.Add(dep).After(now) {
			sts := stopTimeIndexByTrip[st.TripId]
			for _, st2 := range sts {
				for _, v := range path {
					if st2.StopId == v {
						log.Println(st2.DepartureTime)
					}
				}
			}
			if c >= 5 {
				break
			}

			c++
		}
	}

}

func parseTime(data string) (time.Duration, error) {
	data = strings.Replace(data, ":", "h", 1)
	data = strings.Replace(data, ":", "m", 1)
	data = data + "s"

	return time.ParseDuration(data)
}
