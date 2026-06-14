package ClassObjectIntro;

public class ObjectCreation {

	int a = 10;
	static int b = 20;

	public ObjectCreation() {
		System.out.println("in constructor");
	}

	void display() {
		System.out.println(a);
	}

	public static void main(String[] args) {

		ObjectCreation creation = new ObjectCreation();
		creation.display();
		System.out.println(creation.a);
		System.out.println(b);
		System.out.println(creation.b);
		System.out.println(ObjectCreation.b);
	}
}
