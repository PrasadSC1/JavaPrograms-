package Recursion;

public class Fibonacci {

	// Recursive method to calculate Fibonacci number
	public static int fibonacci(int n) {
		if (n == 0) {
			return 0; // Base case
		} else if (n == 1) {
			return 1; // Base case
		} else {
			return fibonacci(n - 1) + fibonacci(n - 2); // Recursive case
		}
	}
	public static void main(String[] args) {
		int number = 15; // Example number
		int result = fibonacci(number);
		System.out.println("The " + number + "th Fibonacci number is " + result);
	}
}