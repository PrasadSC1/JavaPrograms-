package abstraction;

interface DefaultInterface {
	void m1();

	default void m2() {
		System.out.println("default method m2");
	}

	static void m3() {
		System.out.println("Static method m3");
	}
}

class A implements DefaultInterface {
	@Override
	public void m1() {
		System.out.println("class A--Method m1");
	}

	public void m2() {
		System.out.println("over");
	}
}

class B implements DefaultInterface {
	@Override
	public void m1() {
		System.out.println("class B--Method m1");
	}

	void m3() {
		System.out.println("in b m3");
	}
}

public class DefaultInterfaceMethod {

	public static void main(String[] args) {
		A a = new A();
		a.m1();
		a.m2();

		B b = new B();
		b.m1();
		b.m2();
		b.m3();
		DefaultInterface.m3();
	}
}