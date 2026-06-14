package AllException;

public class CompileTimeException {
	void check(int marks) throws NullPointerException {
		if (marks < 50) {
			throw new NullPointerException();
		} else
			System.out.println("no exception occered");
	}

	public static void main(String[] args) {
		CompileTimeException compileTimeException = new CompileTimeException();
		try {
			compileTimeException.check(60);
		} catch (NullPointerException e) {
			System.out.println("excetion occered:");
		}

	}
}
