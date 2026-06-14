package ClassObjectIntro;

//default , public, private,protected

class Parent {
	protected int id = 1;
	String name = "Sujal";

	void display() {
		System.out.println("in pareant class");
	}
}

class base extends Parent {
	int baseVariable = 10;
}

public class Multiplication {
	protected int id1 = 1;

	public static void main(String[] agrs) {
		base base = new base();
		System.out.println(base.id);
		System.out.println(base.name);
		base.display();
	}
}
