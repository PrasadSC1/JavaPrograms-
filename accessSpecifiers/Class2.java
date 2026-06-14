package accessSpecifiers;

public class Class2 {
	public static void main(String[] args) {
		Class1 obj = new Class1();
		System.out.println(obj.x);

		obj.m1();
		Class1.m2();
	}
}