import java.util.ArrayList;
import java.util.List;

/**
 * Diese Klasse speichert Informationen eines Autos.
 * @author Marc Rennhard
 */
public class Auto extends Fahrzeug
{
	private boolean vierradantrieb;
	private List<Verkauf> verkaeufe;

	/**
	 * Konstruktor, um ein Auto zu erzeugen.
	 * @param modell Das Modell 
	 * @param preis Der Preis
	 * @param stueckzahl Die verfuegbare Stueckzahl
	 * @param leistung Die Leistung in PS
	 * @param plaetze Die Sitzplaetze
	 * @param abs Ob das Auto Vierradantrieb hat
	 */
	public Auto(String modell, int preis, int stueckzahl, int leistung, int plaetze, boolean vierradantrieb)
	{
		super(modell, preis, stueckzahl, leistung, plaetze);
		this.vierradantrieb = vierradantrieb;
		verkaeufe = new ArrayList<Verkauf>();
	}

	/**
	 * Kaufe das Auto in der gewuenschten Stueckzahl.
	 * @param anzahl Die gewuenschte Stueckzahl
	 * @param kunde Der Kunde
	 * @return Informationen ueber das Ergebnis des Kaufs
	 */
	public String kaufen(int anzahl, Kunde kunde)
	{
		if (anzahl <= getStueckzahl()) {
			setStueckzahl(getStueckzahl()-anzahl);
			Verkauf verkauf = new Verkauf(kunde, anzahl, anzahl * getPreis());
			verkaeufe.add(verkauf);
			return String.format("%s hat %d Stueck des Modells %s zu insgesamt CHF %d gekauft", kunde.gibInfo(), anzahl, getModell(), (anzahl * getPreis()));

		} else {
			return String.format("Es hat leider nur noch %d Stueck des Modells %s an Lager", getStueckzahl(), getModell());
		}
	}

	/**
	 * Liefert das Modell des Autos.
	 * @return Das Modell
	 */
	public String gibModell() 
	{
		return getModell();
	}

	/**
	 * Setzt den Preis des Autos.
	 * @param preis Der Preis
	 */
	public void setzePreis(int preis) 
	{
		if (preis > 0) {
			setPreis(preis);
		}
	}

	/**
	 * Setze die verfuegbare Stueckzahl des Autos.
	 * @param stueckzahl Die Stueckzahl
	 */
	public void setzeStueckzahl(int stueckzahl) 
	{
		if (stueckzahl >= 0) {
			setStueckzahl(stueckzahl);
		}
	}

	/**
	 * Liefert die Leistung des Autos.
	 * @return Die Leistung
	 */
	public int gibLeistung()
	{
		return getLeistung();
	}

	/**
	 * Liefert die Anzahl Sitzplaetze des Autos.
	 * @return Die Anzahl Plaetze
	 */
	public int gibPlaetze()
	{
		return getPlaetze();
	}

	/**
	 * Liefert ob das Auto Vierradantrieb hat.
	 * @return Ob das Auto Vierradantrieb hat (true) oder nicht
	 */
	public boolean gibVierradantrieb()
	{
		return vierradantrieb;
	}

	/**
	 * Gibt Informationen des Autos zurueck.
	 * @return Informationen des Verkaufs
	 */
	public String gibInfo() {
		String resultat = String.format("Modell %s, %d Fahrzeuge zu je CHF %d an Lager\n", getModell(), getStueckzahl(), getPreis());
		resultat += "Bereits erfolgte Verkaeufe:\n";
		for (Verkauf verkauf : verkaeufe) {
			resultat += verkauf.gibInfo() + "\n";
		}
		return resultat;
	}
}
