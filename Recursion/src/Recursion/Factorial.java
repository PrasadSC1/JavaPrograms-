package Recursion;

public class Factorial {
	// Recursive method to calculate factorial
	public static int factorial(int n) {
		// Base case: 0! and 1! are both 1
		if (n == 0 || n == 1) {
			return 1;
		}
		// Recursive case: n! = n * (n-1)!
		else {
			return n * factorial(n - 1);
		}
	}
	public static void main(String[] args) {
		int number = 5; // Example number
		int result = factorial(number);
		System.out.println("The factorial of " + number + " is " + result);
	}
}