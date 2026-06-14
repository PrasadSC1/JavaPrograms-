package AllException;

public class ThrowsKeyward {

	static void m1() throws NullPointerException {
		m2();
	}

	static void m2() throws NullPointerException {
		m3();
	}

	static void m3() throws NullPointerException {
		m4();
	}

	static void m4() throws NullPointerException {
		m5();
	}

	static void m5() throws NullPointerException {
		String s = null;
		System.out.println(s.length());
	}

	public static void main(String[] args) {

		try {
			m1();
		} catch (NullPointerException e) {
			System.out.println("catched");
		}
	}
}