package AllException;

class Arithmetic extends Exception {
	public Arithmetic() {
		super();
		System.out.println(11);

	}
}

class Operation {
	static void divide(int dividend, int divisor) throws Arithmetic {
		if (divisor == 0)
			throw new Arithmetic();
		else {
			int result = dividend / divisor;
			System.out.println(result);
		}
	}
}

public class UserDefinedException {

	public static void main(String[] args) {
		try {
			Operation.divide(20, 0);
			System.out.println(1);
		} catch (Arithmetic e) {
			System.out.println("checked");
		}
	}
}