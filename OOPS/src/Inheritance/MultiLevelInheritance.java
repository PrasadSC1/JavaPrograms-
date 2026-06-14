package Inheritance;

class Person1 {
	String name;
	int id;

	Person1(String name, int id) {
		this.name = name;
		this.id = id;
	}
}

class Employeee extends Person1 {
	String dept;

	Employeee(String name, int id, String dept) {
		super(name, id);
		this.dept = dept;
	}
}

class Manager extends Employeee {
	int teamSize;

	Manager(String name, int id, String dept, int teamSize) {
		super(name, id, dept);
		this.teamSize = teamSize;
	}

	void display() {
		System.out.println(name);
		System.out.println(id);
		System.out.println(dept);
		System.out.println(teamSize);
	}
}

public class MultiLevelInheritance {

	public static void main(String[] args) {
		Manager ob = new Manager("Prasad", 101, "IT", 10);
		ob.display();
	}
}