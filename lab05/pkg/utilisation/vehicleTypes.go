package utilisation

func Tram2000_Be_4_6() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "Tram 2000 Einzeltraktion",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func Tram2000_Be_4_6_Be_4_6() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "Tram 2000 Doppeltraktion",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            4,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
		},
	}
}

func Tram2000_Be_4_6_Be_2_4() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "Tram 2000 Einzeltraktion mit Pony",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 0,
			},
		},
	}
}

func Tram2000_Be_4_8() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "Tram 2000 Einzeltraktion mit Sänfte",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func Tram2000_Be_4_8_Be_2_4() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "Tram 2000 Einzeltraktion mit Sänfte und Pony",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            4,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 0,
			},
		},
	}
}

func Cobra_Be_5_6() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "Cobra-Tram",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            4,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            5,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func Flexity_Be_6_8() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "Flexity",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            4,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            5,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func SBB_Re_450() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "S-Bahn 1990 Einzeltraktion",
		Wagons: []Wagon{
			{ // Locomotive
				WagonNumber:            1,
				AcceptsPassengers:      0, // !
				IsFirstClass:           0,
				IsSecondClass:          0,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 0,
			},
			{ // Stepless wagon
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1, // !
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{ // Mixed class wagon
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           1, // !
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // Second class wagon
				WagonNumber:            4,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func SBB_Re_450_x2() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "S-Bahn 1990 Doppeltraktion",
		Wagons: []Wagon{
			{ // Locomotive
				WagonNumber:            1,
				AcceptsPassengers:      0, // !
				IsFirstClass:           0,
				IsSecondClass:          0,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 0,
			},
			{ // Stepless wagon
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1, // !
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{ // Mixed class wagon
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           1, // !
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // Second class wagon
				WagonNumber:            4,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},

			{ // Locomotive
				WagonNumber:            5,
				AcceptsPassengers:      0, // !
				IsFirstClass:           0,
				IsSecondClass:          0,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 0,
			},
			{ // Stepless wagon
				WagonNumber:            6,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1, // !
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{ // Mixed class wagon
				WagonNumber:            7,
				AcceptsPassengers:      1,
				IsFirstClass:           1, // !
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // Second class wagon
				WagonNumber:            8,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func SBB_Re_450_x3() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "S-Bahn 1990 Dreifachtraktion",
		Wagons: []Wagon{
			{ // Locomotive
				WagonNumber:            1,
				AcceptsPassengers:      0, // !
				IsFirstClass:           0,
				IsSecondClass:          0,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 0,
			},
			{ // Stepless wagon
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1, // !
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{ // Mixed class wagon
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           1, // !
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // Second class wagon
				WagonNumber:            4,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},

			{ // Locomotive
				WagonNumber:            5,
				AcceptsPassengers:      0, // !
				IsFirstClass:           0,
				IsSecondClass:          0,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 0,
			},
			{ // Stepless wagon
				WagonNumber:            6,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1, // !
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{ // Mixed class wagon
				WagonNumber:            7,
				AcceptsPassengers:      1,
				IsFirstClass:           1, // !
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // Second class wagon
				WagonNumber:            8,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},

			{ // Locomotive
				WagonNumber:            9,
				AcceptsPassengers:      0, // !
				IsFirstClass:           0,
				IsSecondClass:          0,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 0,
			},
			{ // Stepless wagon
				WagonNumber:            10,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1, // !
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{ // Mixed class wagon
				WagonNumber:            11,
				AcceptsPassengers:      1,
				IsFirstClass:           1, // !
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // Second class wagon
				WagonNumber:            12,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func SBB_RABe_514() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "S-Bahn 2000 Einzeltraktion",
		Wagons: []Wagon{
			{ // Pure 1st class wagon
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           1, // !
				IsSecondClass:          0, // !
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{ // 2nd class wagon
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            4,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func SBB_RABe_514_x2() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "S-Bahn 2000 Doppeltraktion",
		Wagons: []Wagon{
			{ // Pure 1st class wagon
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           1, // !
				IsSecondClass:          0, // !
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{ // 2nd class wagon
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            4,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},

			{ // Pure 1st class wagon
				WagonNumber:            5,
				AcceptsPassengers:      1,
				IsFirstClass:           1, // !
				IsSecondClass:          0, // !
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{ // 2nd class wagon
				WagonNumber:            6,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            7,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            8,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func SBB_RABe_514_x3() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "S-Bahn 2000 Dreifachtraktion",
		Wagons: []Wagon{
			{ // Pure 1st class wagon
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           1, // !
				IsSecondClass:          0, // !
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{ // 2nd class wagon
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            4,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},

			{ // Pure 1st class wagon
				WagonNumber:            5,
				AcceptsPassengers:      1,
				IsFirstClass:           1, // !
				IsSecondClass:          0, // !
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{ // 2nd class wagon
				WagonNumber:            6,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            7,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            8,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},

			{ // Pure 1st class wagon
				WagonNumber:            9,
				AcceptsPassengers:      1,
				IsFirstClass:           1, // !
				IsSecondClass:          0, // !
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{ // 2nd class wagon
				WagonNumber:            10,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            11,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            12,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func SBB_RABe_511() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "S-Bahn 2010 Einzeltraktion",
		Wagons: []Wagon{
			{ // 2nd class wagon
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{ // Mixed class wagon
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           1,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            4,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // Mixed class wagon
				WagonNumber:            5,
				AcceptsPassengers:      1,
				IsFirstClass:           1,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            6,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func SBB_RABe_511_x2() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "S-Bahn 2010 Doppeltraktion",
		Wagons: []Wagon{
			{ // 2nd class wagon
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{ // Mixed class wagon
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           1,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            4,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // Mixed class wagon
				WagonNumber:            5,
				AcceptsPassengers:      1,
				IsFirstClass:           1,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            6,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},

			{ // 2nd class wagon
				WagonNumber:            7,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{ // Mixed class wagon
				WagonNumber:            8,
				AcceptsPassengers:      1,
				IsFirstClass:           1,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            9,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            10,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // Mixed class wagon
				WagonNumber:            11,
				AcceptsPassengers:      1,
				IsFirstClass:           1,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            12,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func SBB_Re_420_HVZ_D() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "S-Bahn HVZ-D",
		Wagons: []Wagon{
			{ // Locomotive
				WagonNumber:            1,
				AcceptsPassengers:      0,
				IsFirstClass:           0,
				IsSecondClass:          0,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 0,
			},
			{ // 2nd class wagon
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{ // Mixed class wagon
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           1,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            4,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            5,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // Mixed class wagon
				WagonNumber:            6,
				AcceptsPassengers:      1,
				IsFirstClass:           1,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{ // 2nd class wagon
				WagonNumber:            7,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
			{ // Locomotive
				WagonNumber:            8,
				AcceptsPassengers:      0,
				IsFirstClass:           0,
				IsSecondClass:          0,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 0,
			},
		},
	}
}

func Thurbo_RABe_526_2_6() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "Thurbo GTW 2/6 Einzeltraktion",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           1,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           1,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func Thurbo_RABe_526_2_6_x2() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "Thurbo GTW 2/6 Doppeltraktion",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           1,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           1,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           1,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            4,
				AcceptsPassengers:      1,
				IsFirstClass:           1,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func Thurbo_RABe_526_2_8() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "Thurbo GTW 2/8 Einzeltraktion",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           1,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           1,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func Thurbo_RABe_526_2_8_x2() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "Thurbo GTW 2/8 Doppeltraktion",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           1,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           1,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            4,
				AcceptsPassengers:      1,
				IsFirstClass:           1,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            5,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            6,
				AcceptsPassengers:      1,
				IsFirstClass:           1,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func FB_Be_4_4() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "FB 2000 Einzeltraktion",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func FB_Be_8_8() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "FB 2000 Doppeltraktion",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            4,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func FB_Be_4_6() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "FB Niederflurzug",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            4,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func SZU_Be_510() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "Uetliberg-Bahn Einzeltraktion",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func SZU_Be_510_x2() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "Uetliberg-Bahn Doppeltraktion",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            4,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            5,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            6,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func SOB_RABe_526() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "SOB Regionalzug",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           1,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            4,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func AVA_ABe_4_8() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "Dietikon-Bremgarten-Wohlen Bahn",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           1,
				IsSecondClass:          0,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func Niederflurbus() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "Niederflurbus",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 0,
			},
		},
	}
}

func Niederflur_Gelenkbus() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "Niederflur-Gelenkbus",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func Gelenk_Trolleybus() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "Gelenk-Trolleybus",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func Doppel_Gelenk_Trolleybus() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "Doppelgelenk-Trolleybus",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 0,
			},
			{
				WagonNumber:            2,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     1,
				CanMoveToPreviousWagon: 1,
			},
			{
				WagonNumber:            3,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 1,
			},
		},
	}
}

func Standseilbahn() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "Standseilbahn",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 0,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 0,
			},
		},
	}
}

func StandseilbahnRollstuhlgängig() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "Standseilbahn, rollstuhlgängig",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 0,
			},
		},
	}
}

func LuftseilbahnRollstuhlgängig() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "Luftseilbahn, rollstuhlgängig",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 0,
			},
		},
	}
}

func GenericVehicle() VehicleConfiguration {
	return VehicleConfiguration{
		Name: "Fahrzeug",
		Wagons: []Wagon{
			{
				WagonNumber:            1,
				AcceptsPassengers:      1,
				IsFirstClass:           0,
				IsSecondClass:          1,
				IsWheelchairAccessible: 1,
				CanMoveToNextWagon:     0,
				CanMoveToPreviousWagon: 0,
			},
		},
	}
}
