package ClassObjectIntro;

public class Student {
	String name;
	int age;
	static String dep = "IT";
	public Student(String sName, int sAge) {
		name = sName;
		age = sAge;
	}
	public Student(String sName, int sAge, String sDep) {
		name = sName;
		age = sAge;
		dep = sDep;
	}
	void display() {
		System.out.println(name);
		System.out.println(age);
		System.out.println(dep);
	}
	public static void main(String[] args) {
		Student student1 = new Student("Prasad", 23);
		student1.display();

		Student student2 = new Student("Prasad1", 24);
		student2.display();

		Student student3 = new Student("Prasad2", 23,"CSE");
		student3.display();
	}
}
