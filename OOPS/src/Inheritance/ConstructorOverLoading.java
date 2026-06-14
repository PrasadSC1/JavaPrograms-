package Inheritance;

class Constructor {
	int id;
	int salary;

	Constructor() {
		id = 0;
		salary = 0;
		// System.out.println(id+" "+salary);
	}

	Constructor(int x) {
		this.id = x;
		// System.out.println(x);
	}

	Constructor(int x, int m) {

		this.id = x;
		this.salary = m;
		// System.out.println(x + " " + m);
	}

	void display() {
		System.out.println(id + " " + salary);
	}

}

public class ConstructorOverLoading {
	public static void main(String[] args) {
		Constructor ob = new Constructor();
		Constructor ob1 = new Constructor(30);
		Constructor ob2 = new Constructor(10, 20);
		ob.display();
		ob1.display();
		ob2.display();
	}
}