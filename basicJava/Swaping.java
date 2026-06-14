package basicJava;

public class Swaping {
	public static void main(String[] args) {
		int a = 2;
		int b = 3;

		System.out.println("Before Swaping");
		System.out.println("a = " + a);
		System.out.println("b = " + b);

		int temp = b;
		b = a;
		a = temp;

		System.out.println("After Swaping");
		System.out.println("a = " + a);
		System.out.println("b = " + b);

	}
}
