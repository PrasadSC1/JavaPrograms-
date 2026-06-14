package Inheritance;

class Test1 {
//	int x = 10;
//	String name = "Prasad";

	void m1(int x) {
//		String name = "Omkar";
		System.out.println(x);
//		System.out.println(name + " " + this.name);
	}

	void m1(int x, int y) {
		this.m1(x);// or we can use only method name
		System.out.println(x + y);
	}

	void m1(float x, float y) {
		// or we can use only method name
		System.out.println(x + y);
	}
}

public class MethodOverLoading {

	public static void main(String[] args) {
		Test1 ob = new Test1();
		ob.m1(5.2f, 6.2f);
		ob.m1(4, 5);
	}
}