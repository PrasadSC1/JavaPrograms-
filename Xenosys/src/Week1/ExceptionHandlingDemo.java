package Week1;

class InvalidAgeException extends Exception {
	public InvalidAgeException(String message) {
		super(message);
	}
}

public class ExceptionHandlingDemo {

	public static void main(String[] args) {
		try {
			handleArithmeticException();
			handleNullPointerException();
			checkAge(15);
		} catch (ArithmeticException e) {
			System.out.println("Caught ArithmeticException: " + e.getMessage());
		} catch (NullPointerException e) {
			System.out.println("Caught NullPointerException: " + e.getMessage());
		} catch (InvalidAgeException e) {
			System.out.println("Caught Custom Exception: " + e.getMessage());
		}
	}

	public static void handleArithmeticException() {
		int a = 10;
		int b = 0;

		int result = a / b;
		System.out.println("Result: " + result);
	}

	public static void handleNullPointerException() {
		String str = null;

		System.out.println(str.length());
	}

	public static void checkAge(int age) throws InvalidAgeException {
		if (age < 18) {
			throw new InvalidAgeException("Age is less than 18. Access Denied.");
		} else {
			System.out.println("Access Granted.");
		}
	}
}
