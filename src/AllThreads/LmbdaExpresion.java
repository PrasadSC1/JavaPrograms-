package AllThreads;

interface I1 {
	void show(int a, int b);
}

public class LmbdaExpresion {
	public static void main(String[] args) {

		I1 i = (a, b) -> {
			System.out.println(a + b);
		};
		i.show(10, 20);
	}
}
