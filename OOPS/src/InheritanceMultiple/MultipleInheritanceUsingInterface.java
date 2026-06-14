package InheritanceMultiple;

interface I1 {
	void m1();
}
interface I2 {
	void m1();
}
interface I3 extends I1, I2 {
	void m3();
}
class Test implements I3{
	@Override
	public void m1() {
		System.out.println("m1 method of I1");
	}
//	@Override
//	public void m1() {
//		System.out.println("m2 method of I2");
//	}
	@Override
	public void m3() {
		System.out.println("m3 method of I3");
	}
}
public class MultipleInheritanceUsingInterface {

	public static void main(String[] args) {	
		Test obj = new Test();
		obj.m1();
		//obj.m2();
		obj.m3();
	}
}