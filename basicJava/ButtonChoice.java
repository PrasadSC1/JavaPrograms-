package basicJava;

import java.util.Scanner;

public class ButtonChoice {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Button Choice : ");
		int button = sc.nextInt();

		// if (button == 1) {
		// System.out.println("Hello");
		// }else if (button == 2) {
		// System.out.println("Namaste");
		// }else if (button == 3) {
		// System.out.println("Bonjour");
		// }else{
		// System.out.println("Invalid Button");
		// }
		switch (button) {
		case 1:
			System.out.println("Monday");
			break;
		case 2:
			System.out.println("Tue");
			break;
		case 3:
			System.out.println("Wed");
			break;
		case 4:
			System.out.println("Thu");
			break;
		case 5:
			System.out.println("Fri");
			break;
		case 6:
			System.out.println("Sat");
			break;
		case 7:
			System.out.println("Sun");
			break;
		default:
			System.out.println("Invalid Button");
		}
		sc.close();
	}
}