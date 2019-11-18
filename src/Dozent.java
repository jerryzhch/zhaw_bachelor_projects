
public class Dozent {
	private String name;
	private String id;
	private String officenr;
	private String telnr; 


	public Dozent(String name, String id, String officenr, String telnr) {
		super();
		this.name = name;
		this.id = id;
		this.officenr = officenr;
		this.telnr = telnr;
	}

	public String gibInfo() {
		// TODO Auto-generated method stub
		return name + ", ID "+ id;
	}

	public String gibBuero() {
		// TODO Auto-generated method stub
		return officenr;
	}

	public String gibTelefonnummer() {
		// TODO Auto-generated method stub
		return telnr;
	}

}
