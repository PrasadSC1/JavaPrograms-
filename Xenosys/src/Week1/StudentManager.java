package Week1;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentManager {
	private ArrayList<String> students = new ArrayList<>();

	public void addStudent(String name) {
		students.add(name);
		System.out.println(name + " has been added.");
	}

	public void removeStudent(String name) {
		if (students.remove(name)) {
			System.out.println(name + " has been removed.");
		} else {
			System.out.println(name + " not found.");
		}
	}

	public void displayStudents() {
		if (students.isEmpty()) {
			System.out.println("No students in the list.");
		} else {
			System.out.println("Student List:");
			for (String student : students) {
				System.out.println(student);
			}
		}
	}

	public static void main(String[] args) {
		StudentManager manager = new StudentManager();
		Scanner scanner = new Scanner(System.in);

		while (true) {
			System.out.println("\n1. Add Student\n2. Remove Student\n3. Display Students\n4. Exit");
			int choice = scanner.nextInt();
			scanner.nextLine(); // consume the newline character

			switch (choice) {
			case 1:
				System.out.print("Enter student name: ");
				String name = scanner.nextLine();
				manager.addStudent(name);
				break;
			case 2:
				System.out.print("Enter student name to remove: ");
				name = scanner.nextLine();
				manager.removeStudent(name);
				break;
			case 3:
				manager.displayStudents();
				break;
			case 4:
				System.exit(0);
			}
		}
	}
}
