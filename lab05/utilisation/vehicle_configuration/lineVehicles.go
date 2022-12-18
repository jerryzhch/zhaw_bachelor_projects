package vehicle_configuration

func GetVehicleConfiguarionsForLine(line string, linetype int) []VehicleConfiguration {
	switch linetype {
	case 0, 1:
		return getVehicleConfigurationsForTramLine(line)
	case 2, 12:
		return getVehicleConfigurationsForTrainLine(line)
	case 3, 5, 6, 7, 11:
		return getVehicleConfigurationsForBusLine(line)
	case 4:
		return getVehicleConfigurationsForFerryLine(line)
	default:
		return []VehicleConfiguration{GenericVehicle()}
	}
}

// linetype = 0, 1
func getVehicleConfigurationsForTramLine(line string) []VehicleConfiguration {
	switch line {
	case "2":
		return []VehicleConfiguration{Tram2000_Be_4_6_Be_4_6(), Cobra_Be_5_6()}
	case "3":
		return []VehicleConfiguration{Tram2000_Be_4_6_Be_2_4(), Cobra_Be_5_6()}
	case "4":
		return []VehicleConfiguration{Tram2000_Be_4_6_Be_2_4(), Tram2000_Be_4_6_Be_4_6(), Flexity_Be_6_8()}
	case "5":
		return []VehicleConfiguration{Tram2000_Be_4_8(), Tram2000_Be_4_6_Be_2_4(), Cobra_Be_5_6()}
	case "6":
		return []VehicleConfiguration{Tram2000_Be_4_8(), Cobra_Be_5_6()}
	case "7":
		return []VehicleConfiguration{Tram2000_Be_4_8_Be_2_4(), Tram2000_Be_4_6_Be_4_6()}
	case "8":
		return []VehicleConfiguration{Tram2000_Be_4_6(), Tram2000_Be_4_8()}
	case "9":
		return []VehicleConfiguration{Tram2000_Be_4_8(), Tram2000_Be_4_6_Be_2_4(), Cobra_Be_5_6()}
	case "10":
		return []VehicleConfiguration{Cobra_Be_5_6()}
	case "11":
		return []VehicleConfiguration{Tram2000_Be_4_6_Be_4_6(), Flexity_Be_6_8()}
	case "12":
		return []VehicleConfiguration{Cobra_Be_5_6()}
	case "13":
		return []VehicleConfiguration{Tram2000_Be_4_6_Be_4_6(), Cobra_Be_5_6()}
	case "14":
		return []VehicleConfiguration{Tram2000_Be_4_6_Be_4_6(), Flexity_Be_6_8()}
	case "15":
		return []VehicleConfiguration{Tram2000_Be_4_6()}
	case "17":
		return []VehicleConfiguration{Tram2000_Be_4_6_Be_2_4(), Flexity_Be_6_8()}
	default:
		return []VehicleConfiguration{GenericVehicle()}
	}
}

// linetype = 2, 12
func getVehicleConfigurationsForTrainLine(line string) []VehicleConfiguration {
	switch line {
	case "S18":
		return []VehicleConfiguration{FB_Be_4_4(), FB_Be_4_6(), FB_Be_8_8()}
	default:
		return []VehicleConfiguration{GenericVehicle()}
	}
}

// linetype = 3, 5, 6, 7, 11
func getVehicleConfigurationsForBusLine(line string) []VehicleConfiguration {
	switch line {
	case "31":
		return []VehicleConfiguration{Doppel_Gelenk_Trolleybus()}
	case "32":
		return []VehicleConfiguration{Doppel_Gelenk_Trolleybus()}
	case "33":
		return []VehicleConfiguration{Gelenk_Trolleybus()}
	case "46":
		return []VehicleConfiguration{Gelenk_Trolleybus()}
	case "46E":
		return []VehicleConfiguration{Gelenk_Trolleybus()}
	case "72":
		return []VehicleConfiguration{Gelenk_Trolleybus()}
	case "83":
		return []VehicleConfiguration{Gelenk_Trolleybus()}
	case "23": // Seilbahn Rigiblick
		return []VehicleConfiguration{StandseilbahnRollstuhlgängig()}
	case "24": // Polybahn
		return []VehicleConfiguration{Standseilbahn()}
	case "25": // Dolderbahn
		return []VehicleConfiguration{StandseilbahnRollstuhlgängig()}
	case "LAF": // Luftseilbahn Adliswil-Felsenegg
		return []VehicleConfiguration{LuftseilbahnRollstuhlgängig()}
	default:
		return []VehicleConfiguration{Niederflurbus(), Niederflur_Gelenkbus()}
	}
}

// linetype = 4
func getVehicleConfigurationsForFerryLine(line string) []VehicleConfiguration {
	return []VehicleConfiguration{GenericVehicle()}
}
