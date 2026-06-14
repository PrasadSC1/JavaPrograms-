package encapsulation2;  
import encapsulation.EmpInfo;

public class Test {

	public static void main(String[] args) {
		EmpInfo m1 = new EmpInfo();
		m1.setName("Prasad");
		m1.setSalary(550000);

		System.out.println(m1.getName());
		System.out.println(m1.getSalary());
	}
}