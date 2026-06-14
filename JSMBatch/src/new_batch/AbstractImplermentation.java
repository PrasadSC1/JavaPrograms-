package new_batch;

public class AbstractImplermentation implements AbstractionUsingInterface {

	public void display() {
		System.out.println("in display");
	}

	@Override
	public void show() {

		System.out.println("in show");

	}

	public static void main(String[] args) {
		AbstractImplermentation obj = new AbstractImplermentation();
		obj.display();
		obj.show();
	}

}
