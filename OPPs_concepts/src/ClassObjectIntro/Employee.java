package ClassObjectIntro;

public class Employee {
	String name;
	int id;
	String bloodgroup;
	static String companyname = "mass technologies";

	public Employee(String Ename, int Eid, String Ebloodgroup) {
		name = Ename;
		id = Eid;
		bloodgroup = Ebloodgroup;
	}

	void display() {
		System.out.println(name);
		System.out.println(id);
		System.out.println(bloodgroup);
		System.out.println(companyname);
	}

	public static void main(String[] args)

	{

	}

}