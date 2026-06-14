package new_batch;

class Employee {
	int a = 30000;

	int get_salary() {
		return a;
	}
}

class manager extends Employee {
	int b = 5000;

	int get_salary() {
		return a + b;
	}
}

class developer extends Employee {
	int b = 2500;

	int get_salary() {
		return a + b;
	}
}

public class MethodOverridingex {
	public static void main(String[] args) {
		manager obj = new manager();
		int managerSalary = obj.get_salary();
		System.out.println(managerSalary);
		developer c = new developer();
		System.out.println(c.get_salary());

	}
}
