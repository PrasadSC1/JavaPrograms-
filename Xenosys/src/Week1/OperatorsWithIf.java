package Week1;

import java.util.Scanner;

public class OperatorsWithIf {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter first no");
		int x = sc.nextInt();
		System.out.println("enter second no");
		int y = sc.nextInt();

		if (x == y) {
			System.out.println("x and y is same");
			if(x == 11) {
				System.out.println("x is 11");
				if(y==10) {
					System.out.println("y is ten");
				}
				else {
					System.out.println("y is not ten");
				}
			}
			else {
				System.out.println("x is not ten");
			}
		}
	}
}
