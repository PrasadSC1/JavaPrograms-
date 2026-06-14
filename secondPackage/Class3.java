package secondPackage;

import accessSpecifiers.Class1;

public class Class3 extends Class1{
	public static void main(String[] args) {
//		Class1 obj = new Class1();
//		System.out.println(obj.x);
//
//		obj.m1();
//		Class1.m2();
		
		Class3 ob = new Class3();
		System.out.println(ob.x);
		ob.m1();
		Class3.m2();
	}
}