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
	"github.com/gomodule/redigo/redis"
	rg "github.com/redislabs/redisgraph-go"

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

	g graph.Graph[string, string]

	routeIndexById      map[string]*Route
	routeIndexByTrip    map[string]*Route
	routeEdgeIndex      map[string]map[string]bool
	stopIndexByName     map[string][]*Stop
	stopIndexById       map[string]*Stop
	stopTimeIndexByTrip map[string][]*StopTime
	stopTimeIndexByStop map[string][]*StopTime
	tripIndexById       map[string]*Trip
	calIndexByService   map[string]*Calendar
	calIndexByTrip      map[string]*Calendar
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

func (m *Manager) SaveState() error {
	os.MkdirAll("tmp/state/", os.ModePerm)

	for k, v := range files {
		f, err := os.Create("tmp/state/" + k + ".bin")
		if err != nil {
			return err
		}
		defer f.Close()

		if err := gob.NewEncoder(f).Encode(v); err != nil {
			return err
		}
	}
	return nil
}

func (m *Manager) RestoreState() error {
	log.Println("restoring state")

	bar := pb.StartNew(len(files))
	defer bar.Finish()

	for k, v := range files {
		f, err := os.Open("tmp/state/" + k + ".bin")
		if err != nil {
			return err
		}
		defer f.Close()

		if err := gob.NewDecoder(f).Decode(v); err != nil {
			return err
		}
		bar.Increment()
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

func (m *Manager) BuildTimetable() {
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
					var (
						start = c.StartDate
						end   = c.EndDate

						arr = st.ArrivalTime
						dep = st.DepartureTime
					)

					for start.Before(end) {
						if (c.Monday && start.Weekday() == time.Monday) ||
							(c.Tuesday && start.Weekday() == time.Tuesday) ||
							(c.Wednesday && start.Weekday() == time.Wednesday) ||
							(c.Thursday && start.Weekday() == time.Thursday) ||
							(c.Friday && start.Weekday() == time.Friday) ||
							(c.Saturday && start.Weekday() == time.Saturday) ||
							(c.Sunday && start.Weekday() == time.Sunday) {
							stopTimeTableEntries = append(stopTimeTableEntries, StopTimeTableEntry{
								StopId:        st.StopId,
								TripId:        st.TripId,
								ArrivalTime:   start.Add(arr),
								DepartureTime: start.Add(dep),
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

func binarySearchNextStopTime(haystack []*StopTime) int {
	var (
		low              = 0
		high             = len(haystack) - 1
		now              = time.Now()
		year, month, day = now.Date()
		begin            = time.Date(year, month, day, 0, 0, 0, 0, now.Location())
	)

	for low <= high {
		median := (low + high) / 2

		if (median == 0 && begin.Add(haystack[median].DepartureTime).After(now)) ||
			(median > 0 && begin.Add(haystack[median].DepartureTime).After(now) && begin.Add(haystack[median-1].DepartureTime).Before(now)) {
			return median
		} else if begin.Add(haystack[median].DepartureTime).Before(now) {
			low = median + 1
		} else {
			high = median - 1
		}
	}

	return -1
}

func (m *Manager) BuildIndex() {
	m.g = graph.New(graph.StringHash, graph.Weighted())

	m.routeIndexById = make(map[string]*Route)
	m.routeIndexByTrip = make(map[string]*Route)
	m.routeEdgeIndex = make(map[string]map[string]bool)
	m.stopIndexByName = make(map[string][]*Stop)
	m.stopIndexById = make(map[string]*Stop)
	m.stopTimeIndexByTrip = make(map[string][]*StopTime)
	m.stopTimeIndexByStop = make(map[string][]*StopTime)
	m.tripIndexById = make(map[string]*Trip)
	m.calIndexByService = make(map[string]*Calendar)
	m.calIndexByTrip = make(map[string]*Calendar)

	for i := range routes {
		m.routeIndexById[routes[i].ID] = &routes[i]
	}

	for i := range calendars {
		m.calIndexByService[calendars[i].ServiceId] = &calendars[i]
	}

	for i := range trips {
		m.tripIndexById[trips[i].ID] = &trips[i]
		m.routeIndexByTrip[trips[i].ID] = m.routeIndexById[trips[i].RouteId]
		m.calIndexByTrip[trips[i].ID] = m.calIndexByService[trips[i].ServiceId]
	}

	for i := range stops {
		m.stopIndexByName[stops[i].Name] = append(m.stopIndexByName[stops[i].Name], &stops[i])
		m.stopIndexById[stops[i].ID] = &stops[i]
	}

	for i := range stopTimes {
		m.stopTimeIndexByTrip[stopTimes[i].TripId] = append(m.stopTimeIndexByTrip[stopTimes[i].TripId], &stopTimes[i])
		m.stopTimeIndexByStop[stopTimes[i].StopId] = append(m.stopTimeIndexByStop[stopTimes[i].StopId], &stopTimes[i])
	}

	for _, v := range m.stopTimeIndexByTrip {
		sort.Slice(v, func(i, j int) bool {
			seq0 := v[i].StopSequence
			seq1 := v[j].StopSequence
			return seq0 < seq1
		})
	}

	for _, v := range m.stopTimeIndexByStop {
		sort.Slice(v, func(i, j int) bool {
			dep0 := v[i].DepartureTime
			dep1 := v[j].DepartureTime
			return dep0 < dep1
		})
	}

	for _, s := range stops {
		m.g.AddVertex(s.ID)
	}

	for _, sts := range m.stopTimeIndexByTrip {
		for i, st := range sts {
			if i+1 >= len(sts) {
				continue
			}

			diff := sts[i+1].ArrivalTime - st.DepartureTime

			m.g.AddEdge(st.StopId, sts[i+1].StopId, graph.EdgeWeight(int(diff.Seconds())))

			if m.routeEdgeIndex[st.StopId+"->"+sts[i+1].StopId] == nil {
				m.routeEdgeIndex[st.StopId+"->"+sts[i+1].StopId] = make(map[string]bool)
			}
			m.routeEdgeIndex[st.StopId+"->"+sts[i+1].StopId][m.routeIndexByTrip[st.TripId].ID] = true
		}
	}

	for _, t := range transfers {
		if t.TransferType == "2" {
			min, err := strconv.Atoi(t.MinTransferTime)
			if err != nil {
				continue
			}

			m.g.AddEdge(t.FromStopId, t.ToStopId, graph.EdgeWeight(min))
		}
	}
}

func (m *Manager) BuildDistributedIndex() {
	conn, err := redis.Dial("tcp", "localhost:6379")
	if err != nil {
		log.Fatalln(err)
	}
	defer conn.Close()

	nodes := make(map[string]*rg.Node)

	g := rg.GraphNew("cis", conn)
	if err := g.Delete(); err != nil {
		log.Println("could not delete graph cis:", err)
	}

	for _, s := range stops {
		n := &rg.Node{
			Label: "stop",
			Properties: map[string]interface{}{
				"id":   s.ID,
				"name": s.Name,
			},
		}

		g.AddNode(n)
		nodes[s.ID] = n
	}

	for _, t := range trips {
		n := &rg.Node{
			Label: "trip",
			Properties: map[string]interface{}{
				"id": t.ID,
			},
		}

		g.AddNode(n)
		nodes[t.ID] = n
	}

	edgeAlreadyExists := make(map[string]bool)
	// tripEdgeAlreadyExists := make(map[string]bool)
	for _, sts := range m.stopTimeIndexByTrip {
		for i, st := range sts {
			// if !tripEdgeAlreadyExists[st.StopId+"->"+st.TripId] {
			// 	edge := rg.Edge{
			// 		Source:      nodes[st.StopId],
			// 		Relation:    "belongs_to_trip",
			// 		Destination: nodes[st.TripId],
			// 	}

			// 	g.AddEdge(&edge)

			// 	tripEdgeAlreadyExists[st.StopId+"->"+st.TripId] = true
			// }

			if i+1 >= len(sts) {
				continue
			}

			if edgeAlreadyExists[st.StopId+"->"+sts[i+1].StopId] {
				continue
			}

			edge := rg.Edge{
				Source:      nodes[st.StopId],
				Relation:    "next_stop",
				Destination: nodes[sts[i+1].StopId],
			}

			g.AddEdge(&edge)

			edgeAlreadyExists[st.StopId+"->"+sts[i+1].StopId] = true
		}
	}

	for _, t := range transfers {
		if t.TransferType == "2" {
			// min, err := strconv.Atoi(t.MinTransferTime)
			// if err != nil {
			// 	continue
			// }

			edge := rg.Edge{
				Source:      nodes[t.FromStopId],
				Relation:    "transfer",
				Destination: nodes[t.ToStopId],
			}

			g.AddEdge(&edge)
		}
	}

	if _, err := g.Commit(); err != nil {
		log.Fatalln("could not commit graph:", err)
	}
}

func (m *Manager) PlanTrip(from, to string) []Connection {
	var (
		stopFrom *Stop
		stopTo   *Stop
	)

	stopFrom = m.stopIndexByName[from][0]
	stopTo = m.stopIndexByName[to][0]

	path, err := graph.ShortestPath(m.g, stopFrom.ID, stopTo.ID)
	if err != nil {
		log.Fatalln(err)
	}

	for i, id := range path {
		s := m.stopIndexById[id]
		log.Println(s.ID, s.Name)

		if i+1 >= len(path) {
			break
		}

		for id, _ := range m.routeEdgeIndex[path[i]+"->"+path[i+1]] {
			log.Println(id)
		}
	}

	stopTimes := m.stopTimeIndexByStop[path[0]]
	now := time.Now()
	year, month, day := now.Date()
	begin := time.Date(year, month, day, 0, 0, 0, 0, now.Location())

	log.Println(begin)

	var connections []Connection

	offset := binarySearchNextStopTime(stopTimes)
	for max := offset + 10; offset < max && offset < len(stopTimes); offset++ {
		st := stopTimes[offset]

		if !m.tripActive(st.TripId) {
			max++
			continue
		}

		stopsByTrip := m.stopTimeIndexByTrip[st.TripId]

		start := 0
		end := 0
		for i, stopByTrip := range stopsByTrip {
			if stopByTrip == st {
				start = i
				break
			}
		}

		for i := start; i < len(stopsByTrip); i++ {
			if path[len(path)-1] == stopsByTrip[i].StopId {
				end = i
				break
			}
		}

		if end < start {
			max++
			continue
		}

		startStop := stopsByTrip[start]
		endStop := stopsByTrip[end]
		line := m.routeIndexById[m.tripIndexById[startStop.TripId].RouteId]

		pred, _ := reliability(endStop.StopId, begin.Add(endStop.ArrivalTime))
		ur, _ := vehicleUtilisation(line.Type, line.ShortName, begin.Add(startStop.DepartureTime))

		con := Connection{
			LineType:             line.Type,
			LineName:             line.ShortName,
			DepartureTime:        begin.Add(startStop.DepartureTime),
			ArrivalTime:          begin.Add(endStop.ArrivalTime),
			EstimatedReliability: pred,
			Usability:            ur,
		}

		connections = append(connections, con)
	}

	return connections
}

func (m *Manager) tripActive(tripId string) bool {
	now := time.Now()
	weekday := now.Weekday()
	cal := m.calIndexByTrip[tripId]

	switch weekday {
	case time.Monday:
		return cal.Monday
	case time.Tuesday:
		return cal.Tuesday
	case time.Wednesday:
		return cal.Wednesday
	case time.Thursday:
		return cal.Thursday
	case time.Friday:
		return cal.Friday
	case time.Saturday:
		return cal.Saturday
	case time.Sunday:
		return cal.Sunday
	}

	return false
}
