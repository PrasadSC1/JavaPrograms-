package ComparatorExample;

public class Student {

	int tenth;
	int twelth;
	int ug;
	int pg;

	public Student(int tenth, int twelth, int ug, int pg) {
		super();
		this.tenth = tenth;
		this.twelth = twelth;
		this.ug = ug;
		this.pg = pg;
	}

	@Override
	public String toString() {
		return "Student [tenth=" + tenth + ", twelth=" + twelth + ", ug=" + ug + ", pg=" + pg + "]";
	}
}