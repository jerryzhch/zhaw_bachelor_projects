package vehicle_configuration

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
