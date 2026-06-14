package basicJava;

import java.util.Scanner;

public class CompoundInt {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
		System.out.print("Enter Principle Amount : ");
		int p = sc.nextInt();

         
		System.out.print("Enter Rate of interest : ");
		double r = sc.nextDouble();
         
		System.out.print("Enter Time period : ");
		int t = sc.nextInt();

         
		System.out.print("Enter Compounding Time period : ");
		int n = sc.nextInt();

        double fPart = 1 + r / n;
        int sPart = n * t;

        double A = p * Math.pow(fPart, sPart);

        System.out.println(A);
        sc.close();
    }
}
