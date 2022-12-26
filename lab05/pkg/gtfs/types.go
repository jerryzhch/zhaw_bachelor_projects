package gtfs

import (
	"time"

	"github.zhaw.ch/ServerlessBuddies/scad-laboratories/lab05/pkg/utilisation"
)

type StopTimeTableEntry struct {
	StopId        string
	TripId        string
	ArrivalTime   time.Time
	DepartureTime time.Time
}

type Agency struct {
	ID       string `csv:"agency_id"`
	Name     string `csv:"agency_name"`
	Url      string `csv:"agency_url"`
	Timezone string `csv:"agency_timezone"`
	Lang     string `csv:"agency_lang"`
	Phone    string `csv:"agency_phone"`
	FareUrl  string `csv:"agency_fare_url"`
	Email    string `csv:"agency_email"`
}

type Stop struct {
	ID                 string `csv:"stop_id"`
	Code               string `csv:"stop_code"`
	Name               string `csv:"stop_name"`
	Desc               string `csv:"stop_desc"`
	Lat                string `csv:"stop_lat"`
	Lon                string `csv:"stop_lon"`
	ZoneId             string `csv:"zone_id"`
	Url                string `csv:"stop_url"`
	LocationType       string `csv:"location_type"`
	ParentStation      string `csv:"parent_station"`
	Timezone           string `csv:"stop_timezone"`
	WheelchairBoarding string `csv:"wheelchair_boarding"`
	LevelId            string `csv:"level_id"`
	PlatformCode       string `csv:"platform_code"`
}

type Route struct {
	ID                string `csv:"route_id"`
	AgencyId          string `csv:"agency_id"`
	ShortName         string `csv:"route_short_name"`
	LongName          string `csv:"route_long_name"`
	Desc              string `csv:"route_desc"`
	Type              string `csv:"route_type"`
	Url               string `csv:"route_url"`
	Color             string `csv:"route_color"`
	TextColor         string `csv:"route_text_color"`
	SortOrder         string `csv:"route_sort_order"`
	ContinuousPickup  string `csv:"continuous_pickup"`
	ContinuousDropOff string `csv:"continuous_drop_off"`
}

type Trip struct {
	ID                   string `csv:"trip_id"`
	RouteId              string `csv:"route_id"`
	ServiceId            string `csv:"service_id"`
	HeadSign             string `csv:"trip_headsign"`
	ShortName            string `csv:"trip_short_name"`
	DirectionId          string `csv:"direction_id"`
	BlockId              string `csv:"block_id"`
	ShapeId              string `csv:"shape_id"`
	WheelchairAccessible string `csv:"wheelchair_accessible"`
	BikesAllowed         string `csv:"bikes_allowed"`
}

type StopTime struct {
	TripId            string        `csv:"trip_id"`
	ArrivalTime       time.Duration `csv:"arrival_time"`
	DepartureTime     time.Duration `csv:"departure_time"`
	StopId            string        `csv:"stop_id"`
	StopSequence      int           `csv:"stop_sequence"`
	StopHeadsign      string        `csv:"stop_headsign"`
	PickupType        string        `csv:"pickup_type"`
	DropOffType       string        `csv:"drop_off_type"`
	ContinuousPickup  string        `csv:"continuous_pickup"`
	ContinuousDropOff string        `csv:"continuous_drop_off"`
	ShapeDistTraveled string        `csv:"shape_dist_traveled"`
	Timepoint         string        `csv:"timepoint"`
}

type Calendar struct {
	ServiceId string    `csv:"service_id"`
	Monday    string    `csv:"monday"`
	Tuesday   string    `csv:"tuesday"`
	Wednesday string    `csv:"wednesday"`
	Thursday  string    `csv:"thursday"`
	Friday    string    `csv:"friday"`
	Saturday  string    `csv:"saturday"`
	Sunday    string    `csv:"sunday"`
	StartDate time.Time `csv:"start_date"`
	EndDate   time.Time `csv:"end_date"`
}

type CalendarDate struct {
	ServiceId     string    `csv:"service_id"`
	Date          time.Time `csv:"date"`
	ExceptionType string    `csv:"exception_type"`
}

type Transfer struct {
	FromStopId      string `csv:"from_stop_id"`
	ToStopId        string `csv:"to_stop_id"`
	TransferType    string `csv:"transfer_type"`
	MinTransferTime string `csv:"min_transfer_time"`
}

type FeedInfo struct {
	PublisherName string `csv:"feed_publisher_name"`
	PublisherUrl  string `csv:"feed_publisher_url"`
	Lang          string `csv:"feed_lang"`
	DefaultLang   string `csv:"default_lang"`
	StartDate     string `csv:"feed_start_date"`
	EndDate       string `csv:"feed_end_date"`
	Version       string `csv:"feed_version"`
	ContactEmail  string `csv:"feed_contact_email"`
	ContactUrl    string `csv:"feed_contact_url"`
}

// [
//
//	{
//	    lineType: ENUM int,
//	    lineName: S18,
//	    departureTime: 2022-12-09T15:35:34,
//	    arrivalTime: 2022-12-09T15:35:34,
//	    estimatedReliability: 4,
//	    usability: [
//	        {
//	        wagonNumber: 3,
//	        isFirstClass: true / false,
//	        isSecondClass: true / false,
//	        usageLevel: 0-12,
//	        },
//	        ...
//	    ]
//	}
//
// ]
type Connection struct {
	LineType             string                           `json:"line_type,omitempty"`
	LineName             string                           `json:"line_name,omitempty"`
	DepartureTime        time.Time                        `json:"departure_time,omitempty"`
	ArrivalTime          time.Time                        `json:"arrival_time,omitempty"`
	EstimatedReliability float64                          `json:"estimated_reliability,omitempty"`
	Usability            *utilisation.UtilisationResponse `json:"usability,omitempty"`
}
