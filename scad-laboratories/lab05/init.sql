CREATE DATABASE IF NOT EXISTS gtfs CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS gtfs.agency(
    ID VARCHAR(255),
    Name VARCHAR(255),
    Url VARCHAR(255),
    Timezone VARCHAR(255),
    Lang VARCHAR(255),
    Phone VARCHAR(255),
    FareUrl VARCHAR(255),
    Email VARCHAR(255)
);
CREATE TABLE IF NOT EXISTS gtfs.stop(
    ID VARCHAR(255),
    Code VARCHAR(255),
    Name VARCHAR(255),
    `Desc` VARCHAR(255),
    Lat VARCHAR(255),
    Lon VARCHAR(255),
    ZoneId VARCHAR(255),
    Url VARCHAR(255),
    LocationType VARCHAR(255),
    ParentStation VARCHAR(255),
    Timezone VARCHAR(255),
    WheelchairBoarding VARCHAR(255),
    LevelId VARCHAR(255),
    PlatformCode VARCHAR(255)
);
CREATE TABLE IF NOT EXISTS gtfs.route(
    ID VARCHAR(255),
    AgencyId VARCHAR(255),
    ShortName VARCHAR(255),
    LongName VARCHAR(255),
    `Desc` VARCHAR(255),
    Type VARCHAR(255),
    Url VARCHAR(255),
    Color VARCHAR(255),
    TextColor VARCHAR(255),
    SortOrder VARCHAR(255),
    ContinuousPickup VARCHAR(255),
    ContinuousDropOff VARCHAR(255)
);
CREATE TABLE IF NOT EXISTS gtfs.trip(
    ID VARCHAR(255),
    RouteId VARCHAR(255),
    ServiceId VARCHAR(255),
    HeadSign VARCHAR(255),
    ShortName VARCHAR(255),
    DirectionId VARCHAR(255),
    BlockId VARCHAR(255),
    ShapeId VARCHAR(255),
    WheelchairAccessible VARCHAR(255),
    BikesAllowed VARCHAR(255)
);
CREATE TABLE IF NOT EXISTS gtfs.stoptime(
    TripId VARCHAR(255),
    ArrivalTime VARCHAR(255),
    DepartureTime VARCHAR(255),
    StopId VARCHAR(255),
    StopSequence VARCHAR(255),
    StopHeadsign VARCHAR(255),
    PickupType VARCHAR(255),
    DropOffType VARCHAR(255),
    ContinuousPickup VARCHAR(255),
    ContinuousDropOff VARCHAR(255),
    ShapeDistTraveled VARCHAR(255),
    Timepoint VARCHAR(255)
);
CREATE TABLE IF NOT EXISTS gtfs.calendar(
    ServiceId VARCHAR(255),
    Monday VARCHAR(255),
    Tuesday VARCHAR(255),
    Wednesday VARCHAR(255),
    Thursday VARCHAR(255),
    Friday VARCHAR(255),
    Saturday VARCHAR(255),
    Sunday VARCHAR(255),
    StartDate VARCHAR(255),
    EndDate VARCHAR(255)
);
CREATE TABLE IF NOT EXISTS gtfs.calendardate(
    ServiceId VARCHAR(255),
    Date VARCHAR(255),
    ExceptionType VARCHAR(255)
);
CREATE TABLE IF NOT EXISTS gtfs.transfer(
    FromStopId VARCHAR(255),
    ToStopId VARCHAR(255),
    TransferType VARCHAR(255),
    MinTransferTime VARCHAR(255)
);
CREATE TABLE IF NOT EXISTS gtfs.feedinfo(
    PublisherName VARCHAR(255),
    PublisherUrl VARCHAR(255),
    Lang VARCHAR(255),
    DefaultLang VARCHAR(255),
    StartDate VARCHAR(255),
    EndDate VARCHAR(255),
    Version VARCHAR(255),
    ContactEmail VARCHAR(255),
    ContactUrl VARCHAR(255)
);