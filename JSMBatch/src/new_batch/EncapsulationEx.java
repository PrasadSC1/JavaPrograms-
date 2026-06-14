package new_batch;

//create a class as Employee with private fields like employee_id,

//name,blood group with set and get methods and assign the values with setmethods 
//and print the values with getmethods using class EncapsulationEx2

//
class C1 {
	private int num = 10;
	private String name= "ABC";
	private String det = "IT";

	public int getNum() {
		return num;
	}

	
}

public class EncapsulationEx {

	public static void main(String[] args) {
		C1 c1 = new C1();
		c1.getNum();
		c1.callM1();
	}
}
