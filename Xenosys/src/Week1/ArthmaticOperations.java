package Week1;
import java.util.Scanner;
public class ArthmaticOperations {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		int x=sc.nextInt();
		if(x%2==0) {
			System.out.println("x is even");
		}
		else {
			System.out.println("x is odd");
		}
	}
}
