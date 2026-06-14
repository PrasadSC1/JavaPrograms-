package encapsulation;

public class EmpInfo {
	private String name;
	private float salary;

//	void setName(String name) {
//		this.name= name;
//	}
//	void setSalary(float salary) {
//		this.salary=salary;
//	}
	public void setName(String name) {
		this.name = name;
	}
	public void setSalary(float salary) {
		this.salary = salary;
	}
	public String getName() {
		return name;
	}
	public float getSalary() {
		return salary;
	}
}