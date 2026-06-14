package Inheritance;

class Person {
	String name = "Aditya";
	int id = 102;
}

class Employee extends Person {
	String name = "Omkar";
	int id = 101;

	void show() {
		int id = 103;
		System.out.println("For variable of parent class variable:" + super.id);
		System.out.println("For instance variable:" + this.id);
		System.out.println("For local variable:" + id);
	}
}

public class SuperKeyWard {
	public static void main(String[] args) {
		Employee ob = new Employee();
		ob.show();
	}
}