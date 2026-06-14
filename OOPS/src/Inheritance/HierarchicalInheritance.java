package Inheritance;

class P {
	void m1() {
		System.out.println("m1 of class P");
	}
	void m2() {
		System.out.println("m2 of class P");
	}
}
class Q extends P {
	void qM1() {
		System.out.println("bM1 of class Q");
	}
}
class C extends P {
	void cM1() {
		System.out.println("CM1 of class C");
	}
}
public class HierarchicalInheritance {
	public static void main(String[] args) {
		Q b = new Q();
		b.m1();
		b.m2();
		b.qM1();

		C c = new C();
		c.m1();
		c.m2();
		c.cM1();
	}
}