import java.util.ArrayList;
import java.util.List;

/**
 * Diese Klasse speichert Informationen eines Fahrrads.
 * @author Marc Rennhard
 */
public class Fahrrad extends Fahrzeug
{
	private List<Verkauf> verkaeufe;

	/**
	 * Konstruktor, um ein Fahrrad zu erzeugen.
	 * @param modell Das Modell 
	 * @param preis Der Preis
	 * @param stueckzahl Die verfuegbare Stueckzahl
	 * @param gaenge Die Anzah der Gaenge
	 */
	public Fahrrad(String modell, int preis, int stueckzahl, int gaenge)
	{
		super(modell, preis, stueckzahl, gaenge);
		verkaeufe = new ArrayList<Verkauf>();
	}

	/**
	 * Kaufe das Fahrrad in der gewuenschten Stueckzahl.
	 * @param stueckzahlKaufen Die gewuenschte Stueckzahl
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
	 * Liefert das Modell des Fahrrads.
	 * @return Das Modell
	 */
	public String gibModell() 
	{
		return getModell();
	}

	/**
	 * Setzt den Preis des Fahrrads.
	 * @param preis Der Preis
	 */
	public void setzePreis(int preis) 
	{
		if (preis > 0) {
			setPreis(preis);
		}
	}

	/**
	 * Setze die verfuegbare Stueckzahl des Fahrrads.
	 * @param stueckzahl Die Stueckzahl
	 */
	public void setzeStueckzahl(int stueckzahl) 
	{
		if (stueckzahl >= 0) {
			setStueckzahl(stueckzahl);;
		}
	}

	/**
	 * Liefert die Anzahl Gaenge des Fahrrads.
	 * @return Die Anzahl Gaenge
	 */
	public int gibGaenge()
	{
		return getGaenge();
	}

	/**
	 * Gibt Informationen des Fahrrads zurueck.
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
