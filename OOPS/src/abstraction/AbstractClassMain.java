package abstraction;

public class AbstractClassMain extends AbstractClass {

	@Override
	void show() {
		System.out.println("override show()");
	}

	void m1() {
		System.out.println("redefining m1().");
	}

	public static void main(String[] args) {
		AbstractClassMain obj = new AbstractClassMain();

		obj.show();
		obj.m1();
	}
}