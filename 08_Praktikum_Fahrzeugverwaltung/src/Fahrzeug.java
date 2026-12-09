public class Fahrzeug {

	private String modell;
	private int preis;
	private int stueckzahl;
	private int gaenge;
	private int leistung;
	private int plaetze;

	public Fahrzeug(String modell, int preis, int stueckzahl) {

		this.modell = modell;
		this.preis = preis;
		this.stueckzahl = stueckzahl;
	}
	public Fahrzeug(String modell, int preis, int stueckzahl, int gaenge) {

		this.modell = modell;
		this.preis = preis;
		this.stueckzahl = stueckzahl;
		this.gaenge = gaenge;
	}

	public Fahrzeug(String modell, int preis, int stueckzahl, int leistung, int plaetze) {

		this.modell = modell;
		this.preis = preis;
		this.stueckzahl = stueckzahl;
		this.leistung = leistung;
		this.leistung = plaetze;
	}
	
	public String getModell() {
		return modell;
	}

	public void setModell(String modell) {
		this.modell = modell;
	}

	public int getPreis() {
		return preis;
	}

	public void setPreis(int preis) {
		this.preis = preis;
	}

	public int getStueckzahl() {
		return stueckzahl;
	}

	public void setStueckzahl(int stueckzahl) {
		this.stueckzahl = stueckzahl;
	}

	public int getGaenge() {
		return gaenge;
	}

	public void setGaenge(int gaenge) {
		this.gaenge = gaenge;
	}
	public int getLeistung() {
		return leistung;
	}
	public void setLeistung(int leistung) {
		this.leistung = leistung;
	}
	public int getPlaetze() {
		return plaetze;
	}
	public void setPlaetze(int plaetze) {
		this.plaetze = plaetze;
	}



}
