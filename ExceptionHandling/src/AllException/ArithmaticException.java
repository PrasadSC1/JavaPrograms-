package AllException;

public class ArithmaticException {
	public static void main(String[] args) {
		int a = 10;
		String s = null;
		int result = 0;
		try {
			System.out.println("stat1");
			result = a / 0;

			System.out.println("stat3");
		} catch (ArithmeticException e) {
			System.out.println("4");
			System.out.println("infinite..");
			System.out.println("6");
		}
		try {
			System.out.println(s.length());
		} catch (NullPointerException e) {
			System.out.println("give a name");
		}
		// this is also executed after catch block
		System.out.println(result);
		System.out.println("stat8");
	}
}