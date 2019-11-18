import java.util.ArrayList;
import java.util.List;

/**
 * Diese Klasse speichert Informationen eines Motorrads.
 * @author Marc Rennhard
 */
public class Motorrad extends Fahrzeug
{
	private int leistung;
	private boolean abs;
	private List<Verkauf> verkaeufe;

	/**
	 * Konstruktor, um ein Motorrad zu erzeugen.
	 * @param modell Das Modell 
	 * @param preis Der Preis
	 * @param stueckzahl Die verfuegbare Stueckzahl
	 * @param leistung Die Leistung in PS
	 * @param abs Ob das Motorrad ABS hat
	 */
	public Motorrad(String modell, int preis, int stueckzahl, int leistung, boolean abs)
	{
		super(modell, preis, stueckzahl);
		this.leistung = leistung;
		this.abs = abs;
		this.verkaeufe = new ArrayList<Verkauf>();
	}

	/**
	 * Kaufe das Motorrad in der gewuenschten Stueckzahl.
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
	 * Liefert das Modell des Motorrads.
	 * @return Das Modell
	 */
	public String gibModell() 
	{
		return getModell();
	}

	/**
	 * Setzt den Preis des Motorrads.
	 * @param preis Der Preis
	 */
	public void setzePreis(int preis) 
	{
		if (preis > 0) {
			setPreis(preis);
		}
	}

	/**
	 * Setze die verfuegbare Stueckzahl des Motorrads.
	 * @param stueckzahl Die Stueckzahl
	 */
	public void setzeStueckzahl(int stueckzahl) 
	{
		if (stueckzahl >= 0) {
			setStueckzahl(stueckzahl);
		}
	}

	/**
	 * Liefert die Leistung des Motorrads.
	 * @return Die Leistung
	 */
	public int gibLeistung()
	{
		return leistung;
	}

	/**
	 * Liefert ob das Motorrad ABS hat.
	 * @return Ob das Motorrad ABS hat (true) oder nicht
	 */
	public boolean gibAbs()
	{
		return abs;
	}

	/**
	 * Gibt Informationen des Motorrads zurueck.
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
