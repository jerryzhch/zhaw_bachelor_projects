
public class Student {
	private String name;
	private String id;
	private int credits;

	public Student(String name, String id) {
		// TODO Auto-generated constructor stub
		this.name = name;
		this.id = id;
	}

	public void erhoeheCredits(int i) {
		// TODO Auto-generated method stub
		credits += i;

	}

	public String gibInfo() {
		// TODO Auto-generated method stub
		return name + ", ID " + id;
	}

	public int gibCredits() {
		// TODO Auto-generated method stub
		return credits;
	}

}
