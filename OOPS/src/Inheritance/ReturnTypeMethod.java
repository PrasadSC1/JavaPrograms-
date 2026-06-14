package Inheritance;

class Student {
	int rollNo;
	String name;

	public Student() {
		name = null;
		rollNo = 0;
	}

	Student(String x, int rollNo) {
		this();
	}

	void display() {
		System.out.print("Name : " + name + "  RollNo : " + rollNo + "  Marks : ");
	}

	int ResultOfStudent(int sub1, int sub2, int sub3, int sub4) {
		this.display();
		return sub1 + sub2 + sub3 + sub4;
	}
}

public class ReturnTypeMethod {
	public static void main(String[] args) {
		Student ob = new Student();
		System.out.println(ob.ResultOfStudent(0, 0, 0, 0));

		Student ob2 = new Student("Prasad", 50);
		System.out.println(ob2.ResultOfStudent(10, 20, 30, 40));
	}
}