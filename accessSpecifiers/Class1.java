package accessSpecifiers;

public class Class1 {

	// with default access modifier

//	int x = 10;
//	
//	void m1() {
//		System.out.println("default method of Class1");
//	}
//	static void m2() {
//		System.out.println("default non static method of Class1");
//	}
//	Class1(){
//		System.out.println("default cons.. of Class1");
//	}

	// with public access modifier

//	public int x = 10;
//
//	public void m1() {
//		System.out.println("public method of Class1");
//	}
//	public static void m2() {
//		System.out.println("public  method of Class1");
//	}
//	public Class1(){
//		System.out.println("public cons.. of Class1");
//	}

	// with private access modifier

//	private int x = 10;
//	private  void m1() {
//		System.out.println("private non static method of Class1");
//	}
//	private  static void m2() {
//		System.out.println("private non static method of Class1");
//	}
//	private  Class1(){
//		System.out.println("private cons.. of Class1");
//	}
//	public static void main(String[] args) {
//		Class1 obj = new Class1();
//		System.out.println(obj.x);
//
//		obj.m1();
//		Class1.m2();
//	}

	// with protected access modifier

	protected int x = 10;

	protected void m1() {
		System.out.println("protected non static method of Class1");
	}

	protected static void m2() {
		System.out.println("protected static method of Class1");
	}

	protected Class1() {
		System.out.println("protected cons.. of Class1");
	}
}