package Inheritance;
//

//class Temp {
//	String name;
//	int x;
//	float marks;
//
//	Temp(String n, int v, float m) {
//		name = n;
//		x = v;
//		marks = m;
//	}
//}
//
//class Temp1 extends Temp {
//	Temp1(String name, int var, float marks) {
//		super(name, var, marks);
//	}
//
//	void Display() {
//		System.out.println(name + " " + x + " " + marks);
//	}
//}
//
//public class ConsInheriWithAugrs {
//
//	public static void main(String[] args) {
//
//		Temp1 b = new Temp1("Prasad", 5, 90.2f);
//		b.Display();
//	}
//
//}

class C1 {

	void M1() {
		System.out.println("Hii from m1");

	}

	void M2() {
		System.out.println("Hii from m2");
	}

	C1(int n) {
		System.out.println("C1 with zero aurgument is :" + n);
	}
}
class C2 extends C1 {
	C2(int n) {
		super(n);
		System.out.println("C2 with zero aurgument is :" + n);
	}
}
public class ConsInheriWithAugrs {

	public static void main(String[] args) {
		C2 ob = new C2(10);
		ob.M1();
		ob.M2();
	}
}