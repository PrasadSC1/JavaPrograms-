package LambdaFunction;

public class CalculateMethods {

	public static void main(String[] args) {
		Calculate obj = (a, b) -> System.out.println(a + b);

		System.out.println(1);
		obj.add(20, 20);
	}
}