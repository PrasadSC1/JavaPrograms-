package Week1;

import java.util.HashMap;
import java.util.Scanner;

public class EmployeeManager {
	private HashMap<Integer, String> employeeMap = new HashMap<>();

	public void addEmployee(int id, String name) {
		employeeMap.put(id, name);
		System.out.println("Employee " + name + " added with ID: " + id);
	}

	public void getEmployee(int id) {
		String employee = employeeMap.get(id);
		if (employee != null) {
			System.out.println("Employee ID: " + id + ", Name: " + employee);
		} else {
			System.out.println("Employee not found for ID: " + id);
		}
	}

	public static void main(String[] args) {
		EmployeeManager manager = new EmployeeManager();
		Scanner scanner = new Scanner(System.in);

		while (true) {
			System.out.println("\n1. Add Employee\n2. Get Employee\n3. Exit");
			int choice = scanner.nextInt();

			switch (choice) {
			case 1:
				System.out.print("Enter Employee ID: ");
				int id = scanner.nextInt();
				scanner.nextLine(); // consume newline
				System.out.print("Enter Employee Name: ");
				String name = scanner.nextLine();
				manager.addEmployee(id, name);
				break;
			case 2:
				System.out.print("Enter Employee ID to retrieve: ");
				id = scanner.nextInt();
				manager.getEmployee(id);
				break;
			case 3:
				System.exit(0);
			}
		}
	}
}
