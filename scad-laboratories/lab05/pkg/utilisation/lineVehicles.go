package utilisation

func GetVehicleConfigurationsForLine(line string, linetype int) []VehicleConfiguration {
	if linetype >= 100 {
		return GetVehicleConfigurationsForLineSBB(line, linetype)
	} else {
		return GetVehicleConfigurationsForLineZVV(line, linetype)
	}
}

func GetVehicleConfigurationsForLineZVV(line string, linetype int) []VehicleConfiguration {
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

func GetVehicleConfigurationsForLineSBB(line string, linetype int) []VehicleConfiguration {
	mainLineType := linetype / 100 // Truncate SBB line types i.e. 107 => 1

	switch mainLineType {
	case 1:
		return getVehicleConfigurationsForTrainLine(line)
	case 2, 7, 13, 14:
		return getVehicleConfigurationsForBusLine(line)
	case 9:
		return getVehicleConfigurationsForTramLine(line)
	case 10:
		return getVehicleConfigurationsForFerryLine(line)
	default:
		return []VehicleConfiguration{GenericVehicle()}
	}
}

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

func getVehicleConfigurationsForTrainLine(line string) []VehicleConfiguration {
	switch line {
	case "S2":
		return []VehicleConfiguration{SBB_RABe_514(), SBB_RABe_514_x2(), SBB_RABe_514_x3()}
	case "S3":
		return []VehicleConfiguration{SBB_Re_450(), SBB_Re_450_x2(), SBB_Re_450_x3()}
	case "S4": // SZU
		return []VehicleConfiguration{SBB_Re_450(), SBB_Re_450_x2()}
	case "S5":
		return []VehicleConfiguration{SBB_RABe_511(), SBB_RABe_511_x2()}
	case "S6":
		return []VehicleConfiguration{SBB_RABe_514(), SBB_RABe_514_x2(), SBB_RABe_514_x3()}
	case "S7":
		return []VehicleConfiguration{SBB_RABe_514(), SBB_RABe_514_x2(), SBB_RABe_514_x3()}
	case "S8":
		return []VehicleConfiguration{SBB_RABe_514(), SBB_RABe_514_x2(), SBB_RABe_514_x3()}
	case "S9":
		return []VehicleConfiguration{SBB_Re_450(), SBB_Re_450_x2(), SBB_Re_450_x3()}
	case "S10": // SZU
		return []VehicleConfiguration{SZU_Be_510(), SZU_Be_510_x2()}
	case "S11":
		return []VehicleConfiguration{SBB_RABe_511(), SBB_RABe_511_x2()}
	case "S12":
		return []VehicleConfiguration{SBB_RABe_511(), SBB_RABe_511_x2(), SBB_Re_450(), SBB_Re_450_x2(), SBB_Re_450_x3()}
	case "S13": // SOB
		return []VehicleConfiguration{SOB_RABe_526()}
	case "S14":
		return []VehicleConfiguration{SBB_Re_450(), SBB_Re_450_x2(), SBB_Re_450_x3()}
	case "S15":
		return []VehicleConfiguration{SBB_RABe_511(), SBB_RABe_511_x2(), SBB_Re_450(), SBB_Re_450_x2(), SBB_Re_450_x3()}
	case "S16":
		return []VehicleConfiguration{SBB_RABe_514(), SBB_RABe_514_x2(), SBB_RABe_514_x3()}
	case "S17": // AVA
		return []VehicleConfiguration{AVA_ABe_4_8()}
	case "S18":
		return []VehicleConfiguration{FB_Be_4_4(), FB_Be_4_6(), FB_Be_8_8()}
	case "S19":
		return []VehicleConfiguration{SBB_Re_420_HVZ_D()}
	case "S20":
		return []VehicleConfiguration{SBB_Re_420_HVZ_D()}
	case "S21":
		return []VehicleConfiguration{SBB_Re_450(), SBB_Re_450_x2(), SBB_Re_450_x3()}
	case "S23":
		return []VehicleConfiguration{SBB_Re_420_HVZ_D()}
	case "S24":
		return []VehicleConfiguration{SBB_RABe_514(), SBB_RABe_514_x2(), SBB_RABe_514_x3(), SBB_Re_450(), SBB_Re_450_x2(), SBB_Re_450_x3()}
	case "S25":
		return []VehicleConfiguration{SBB_Re_450(), SBB_Re_450_x2(), SBB_Re_450_x3()}
	case "S26": // THURBO
		return []VehicleConfiguration{Thurbo_RABe_526_2_6(), Thurbo_RABe_526_2_6_x2(), Thurbo_RABe_526_2_8(), Thurbo_RABe_526_2_8_x2()}
	case "S29": // THURBO
		return []VehicleConfiguration{Thurbo_RABe_526_2_6(), Thurbo_RABe_526_2_6_x2(), Thurbo_RABe_526_2_8(), Thurbo_RABe_526_2_8_x2()}
	case "S30": // THURBO
		return []VehicleConfiguration{Thurbo_RABe_526_2_6(), Thurbo_RABe_526_2_6_x2(), Thurbo_RABe_526_2_8(), Thurbo_RABe_526_2_8_x2()}
	case "S33":
		return []VehicleConfiguration{SBB_RABe_511(), SBB_RABe_511_x2(), SBB_Re_450(), SBB_Re_450_x2(), SBB_Re_450_x3()}
	case "S35": // THURBO
		return []VehicleConfiguration{Thurbo_RABe_526_2_6(), Thurbo_RABe_526_2_6_x2(), Thurbo_RABe_526_2_8(), Thurbo_RABe_526_2_8_x2()}
	case "S36": // THURBO
		return []VehicleConfiguration{Thurbo_RABe_526_2_6(), Thurbo_RABe_526_2_6_x2(), Thurbo_RABe_526_2_8(), Thurbo_RABe_526_2_8_x2()}
	case "S40": // SOB
		return []VehicleConfiguration{SOB_RABe_526()}
	case "S41": //THURBO
		return []VehicleConfiguration{Thurbo_RABe_526_2_6(), Thurbo_RABe_526_2_6_x2(), Thurbo_RABe_526_2_8(), Thurbo_RABe_526_2_8_x2()}
	case "S42":
		return []VehicleConfiguration{SBB_Re_450(), SBB_Re_450_x2(), SBB_Re_450_x3()}
	default:
		return []VehicleConfiguration{GenericVehicle()}
	}
}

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

func getVehicleConfigurationsForFerryLine(line string) []VehicleConfiguration {
	return []VehicleConfiguration{GenericVehicle()}
}
