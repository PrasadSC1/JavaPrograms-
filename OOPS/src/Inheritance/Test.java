package Inheritance;

public class Test {

	int add(int a, int b) {
		return a + b;
	}

	double add(double a, double b) {
		return a + b;
	}

	String add(String a, String b) {
		return a + b;
	}

	public static void main(String[] args) {
		Test t = new Test();
		System.out.println(t.add(4.2, 4.0));
		System.out.println(t.add(4, 5));
		System.out.println(t.add("Prasad", " Chinchkar"));
	}
}