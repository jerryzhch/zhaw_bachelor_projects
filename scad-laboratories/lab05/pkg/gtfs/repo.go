package gtfs

func (m *Manager) insertAgencies(agencies []Agency) error {
	tx, err := m.db.Begin()
	if err != nil {
		return err
	}
	defer tx.Rollback()

	for _, a := range agencies {
		_, err = m.db.Exec(`
	INSERT INTO gtfs.agency (
        ID,
        Name,
        Url,
        Timezone,
        Lang,
        Phone,
        FareUrl,
        Email
    )
	VALUES (
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?
    );
	`, a.ID, a.Name, a.Url, a.Timezone, a.Lang, a.Phone, a.FareUrl, a.Email)
		if err != nil {
			return err
		}
	}

	if err = tx.Commit(); err != nil {
		return err
	}

	return nil
}

func (m *Manager) insertAgency(a Agency) error {
	_, err := m.db.Exec(`
	INSERT INTO gtfs.agency (
        ID,
        Name,
        Url,
        Timezone,
        Lang,
        Phone,
        FareUrl,
        Email
    )
	VALUES (
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?
    );
	`, a.ID, a.Name, a.Url, a.Timezone, a.Lang, a.Phone, a.FareUrl, a.Email)
	return err
}

func (m *Manager) insertCalendarDates(dates []CalendarDate) error {
	tx, err := m.db.Begin()
	if err != nil {
		return err
	}
	defer tx.Rollback()

	for _, cd := range dates {
		_, err = tx.Exec(`
	INSERT INTO gtfs.calendardate (ServiceId, Date, ExceptionType)
	VALUES (
			?,
			?,
			?
		);
	`, cd.ServiceId, cd.Date, cd.ExceptionType)
		if err != nil {
			return err
		}
	}

	if err = tx.Commit(); err != nil {
		return err
	}

	return nil
}

func (m *Manager) insertCalendarDate(cd CalendarDate) error {
	_, err := m.db.Exec(`
	INSERT INTO gtfs.calendardate (ServiceId, Date, ExceptionType)
	VALUES (
			?,
			?,
			?
		);
	`, cd.ServiceId, cd.Date, cd.ExceptionType)
	return err
}

func (m *Manager) insertCalendars(cals []Calendar) error {
	tx, err := m.db.Begin()
	if err != nil {
		return err
	}
	defer tx.Rollback()

	for _, c := range cals {
		_, err = m.db.Exec(`
	INSERT INTO gtfs.calendar (
        ServiceId,
        Monday,
        Tuesday,
        Wednesday,
        Thursday,
        Friday,
        Saturday,
        Sunday,
        StartDate,
        EndDate
    )
	VALUES (
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?
    );
	`, c.ServiceId, c.Monday, c.Tuesday, c.Wednesday, c.Thursday, c.Friday, c.Saturday, c.Sunday, c.StartDate, c.EndDate)
		if err != nil {
			return err
		}
	}

	if err = tx.Commit(); err != nil {
		return err
	}

	return nil
}

func (m *Manager) insertCalendar(c Calendar) error {
	_, err := m.db.Exec(`
	INSERT INTO gtfs.calendar (
        ServiceId,
        Monday,
        Tuesday,
        Wednesday,
        Thursday,
        Friday,
        Saturday,
        Sunday,
        StartDate,
        EndDate
    )
	VALUES (
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?
    );
	`, c.ServiceId, c.Monday, c.Tuesday, c.Wednesday, c.Thursday, c.Friday, c.Saturday, c.Sunday, c.StartDate, c.EndDate)
	return err
}

func (m *Manager) insertFeedinfos(infos []FeedInfo) error {
	tx, err := m.db.Begin()
	if err != nil {
		return err
	}
	defer tx.Rollback()

	for _, f := range infos {
		_, err = m.db.Exec(`
	INSERT INTO gtfs.feedinfo (
        PublisherName,
        PublisherUrl,
        Lang,
        DefaultLang,
        StartDate,
        EndDate,
        Version,
        ContactEmail,
        ContactUrl
    )
	VALUES (
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?
    );
	`, f.PublisherName, f.PublisherUrl, f.Lang, f.DefaultLang, f.StartDate, f.EndDate, f.Version, f.ContactEmail, f.ContactUrl)
		if err != nil {
			return err
		}
	}

	if err = tx.Commit(); err != nil {
		return err
	}

	return nil
}

func (m *Manager) insertFeedinfo(f FeedInfo) error {
	_, err := m.db.Exec(`
	INSERT INTO gtfs.feedinfo (
        PublisherName,
        PublisherUrl,
        Lang,
        DefaultLang,
        StartDate,
        EndDate,
        Version,
        ContactEmail,
        ContactUrl
    )
	VALUES (
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?
    );
	`, f.PublisherName, f.PublisherUrl, f.Lang, f.DefaultLang, f.StartDate, f.EndDate, f.Version, f.ContactEmail, f.ContactUrl)
	return err
}

func (m *Manager) insertRoutes(routes []Route) error {
	tx, err := m.db.Begin()
	if err != nil {
		return err
	}
	defer tx.Rollback()

	for _, r := range routes {
		_, err = m.db.Exec(`
	INSERT INTO gtfs.route (
        ID,
        AgencyId,
        ShortName,
        LongName,
        `+"`Desc`"+`,
        Type,
        Url,
        Color,
        TextColor,
        SortOrder,
        ContinuousPickup,
        ContinuousDropOff
    )
	VALUES (
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?
    );
	`, r.ID, r.AgencyId, r.ShortName, r.LongName, r.Desc, r.Type, r.Url, r.Color, r.TextColor, r.SortOrder, r.ContinuousPickup, r.ContinuousDropOff)
		if err != nil {
			return err
		}
	}

	if err = tx.Commit(); err != nil {
		return err
	}

	return nil
}

func (m *Manager) insertRoute(r Route) error {
	_, err := m.db.Exec(`
	INSERT INTO gtfs.route (
        ID,
        AgencyId,
        ShortName,
        LongName,
        `+"`Desc`"+`,
        Type,
        Url,
        Color,
        TextColor,
        SortOrder,
        ContinuousPickup,
        ContinuousDropOff
    )
	VALUES (
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?
    );
	`, r.ID, r.AgencyId, r.ShortName, r.LongName, r.Desc, r.Type, r.Url, r.Color, r.TextColor, r.SortOrder, r.ContinuousPickup, r.ContinuousDropOff)
	return err
}

func (m *Manager) insertStopTimes(stopTimes []StopTime) error {
	tx, err := m.db.Begin()
	if err != nil {
		return err
	}
	defer tx.Rollback()

	for _, st := range stopTimes {
		_, err = tx.Exec(`
	INSERT INTO gtfs.stoptime (
        TripId,
        ArrivalTime,
        DepartureTime,
        StopId,
        StopSequence,
        StopHeadsign,
        PickupType,
        DropOffType,
        ContinuousPickup,
        ContinuousDropOff,
        ShapeDistTraveled,
        Timepoint
    )
	VALUES (
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?
    );
	`, st.TripId, st.ArrivalTime, st.DepartureTime, st.StopId, st.StopSequence, st.StopHeadsign, st.PickupType, st.DropOffType, st.ContinuousPickup, st.ContinuousDropOff, st.ShapeDistTraveled, st.Timepoint)
		if err != nil {
			return err
		}
	}

	if err = tx.Commit(); err != nil {
		return err
	}

	return nil
}

func (m *Manager) insertStopTime(st StopTime) error {
	_, err := m.db.Exec(`
	INSERT INTO gtfs.stoptime (
        TripId,
        ArrivalTime,
        DepartureTime,
        StopId,
        StopSequence,
        StopHeadsign,
        PickupType,
        DropOffType,
        ContinuousPickup,
        ContinuousDropOff,
        ShapeDistTraveled,
        Timepoint
    )
	VALUES (
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?
    );
	`, st.TripId, st.ArrivalTime, st.DepartureTime, st.StopId, st.StopSequence, st.StopHeadsign, st.PickupType, st.DropOffType, st.ContinuousPickup, st.ContinuousDropOff, st.ShapeDistTraveled, st.Timepoint)
	return err
}

func (m *Manager) insertStops(stops []Stop) error {
	tx, err := m.db.Begin()
	if err != nil {
		return err
	}
	defer tx.Rollback()

	for _, s := range stops {
		_, err = m.db.Exec(`
	INSERT INTO gtfs.stop (
        ID,
        Code,
        Name,
        `+"`Desc`"+`,
        Lat,
        Lon,
        ZoneId,
        Url,
        LocationType,
        ParentStation,
        Timezone,
        WheelchairBoarding,
        LevelId,
        PlatformCode
    )
	VALUES (
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?
    );
	`, s.ID, s.Code, s.Name, s.Desc, s.Lat, s.Lon, s.ZoneId, s.Url, s.LocationType, s.ParentStation, s.Timezone, s.WheelchairBoarding, s.LevelId, s.PlatformCode)
		if err != nil {
			return err
		}
	}

	if err = tx.Commit(); err != nil {
		return err
	}

	return nil
}

func (m *Manager) insertStop(s Stop) error {
	_, err := m.db.Exec(`
	INSERT INTO gtfs.stop (
        ID,
        Code,
        Name,
        `+"`Desc`"+`,
        Lat,
        Lon,
        ZoneId,
        Url,
        LocationType,
        ParentStation,
        Timezone,
        WheelchairBoarding,
        LevelId,
        PlatformCode
    )
	VALUES (
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?
    );
	`, s.ID, s.Code, s.Name, s.Desc, s.Lat, s.Lon, s.ZoneId, s.Url, s.LocationType, s.ParentStation, s.Timezone, s.WheelchairBoarding, s.LevelId, s.PlatformCode)
	return err
}

func (m *Manager) insertTransfers(transfers []Transfer) error {
	tx, err := m.db.Begin()
	if err != nil {
		return err
	}
	defer tx.Rollback()

	for _, t := range transfers {
		_, err = m.db.Exec(`
	INSERT INTO gtfs.transfer (
        FromStopId,
        ToStopId,
        TransferType,
        MinTransferTime
    )
	VALUES (
        ?,
        ?,
        ?,
        ?
    );
	`, t.FromStopId, t.ToStopId, t.TransferType, t.MinTransferTime)
		if err != nil {
			return err
		}
	}

	if err = tx.Commit(); err != nil {
		return err
	}

	return nil
}

func (m *Manager) insertTransfer(t Transfer) error {
	_, err := m.db.Exec(`
	INSERT INTO gtfs.transfer (
        FromStopId,
        ToStopId,
        TransferType,
        MinTransferTime
    )
	VALUES (
        ?,
        ?,
        ?,
        ?
    );
	`, t.FromStopId, t.ToStopId, t.TransferType, t.MinTransferTime)
	return err
}

func (m *Manager) insertTrips(trips []Trip) error {
	tx, err := m.db.Begin()
	if err != nil {
		return err
	}
	defer tx.Rollback()

	for _, t := range trips {
		_, err = tx.Exec(`
	INSERT INTO gtfs.trip (
        ID,
        RouteId,
        ServiceId,
        HeadSign,
        ShortName,
        DirectionId,
        BlockId,
        ShapeId,
        WheelchairAccessible,
        BikesAllowed
    )
	VALUES (
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?
    );
	`, t.ID, t.RouteId, t.ServiceId, t.HeadSign, t.ShortName, t.DirectionId, t.BlockId, t.ShapeId, t.WheelchairAccessible, t.BikesAllowed)
		if err != nil {
			return err
		}
	}

	if err = tx.Commit(); err != nil {
		return err
	}

	return nil
}

func (m *Manager) insertTrip(t Trip) error {
	_, err := m.db.Exec(`
	INSERT INTO gtfs.trip (
        ID,
        RouteId,
        ServiceId,
        HeadSign,
        ShortName,
        DirectionId,
        BlockId,
        ShapeId,
        WheelchairAccessible,
        BikesAllowed
    )
	VALUES (
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?,
        ?
    );
	`, t.ID, t.RouteId, t.ServiceId, t.HeadSign, t.ShortName, t.DirectionId, t.BlockId, t.ShapeId, t.WheelchairAccessible, t.BikesAllowed)
	return err
}
