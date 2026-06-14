package Recursion;

//Given an array of positive integers, replace every element with the least greater 
//prime number element to its right.
//If there is no prime number element to its right, replace it with -1. 
//For instance, given the array
//[8, 58, 71, 18, 31, 32, 63, 92, 43, 3, 91, 93, 25, 80, 28],

//[31,71,-1,31,43,43,71,-1,-1,-1,-1,-1,-1,-1]

//31 71 -1 31 43 43 -1 -1 -1 -1 -1 -1 -1 -1 -1 
public class Amitiprogram {
	public static boolean isPrime(int num) {
		int count = 0;
		for (int i = 2; i <= num; i++) {
			if (num % i == 0)
				count++;
		}
		if (count > 1)
			return false;
		else
			return true;
	}
	public static void display(int[] arr) {
		for (int i = 0; i < arr.length; i++) {
			int smallerPrime = -1;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] < arr[j] && isPrime(arr[j])) {//finding the prime number and the smaller number
					if (smallerPrime == -1 || arr[j] < smallerPrime) {
						smallerPrime = arr[j];
					}
				}
			}
			arr[i] = smallerPrime;
		}
	}
	public static void main(String[] args) {
		int[] arr = { 8, 58, 71, 18, 31, 32, 63, 92, 43, 3, 91, 93, 25, 80, 28 };
//		Amitiprogram.isPrime(9);
//		System.out.println(Amitiprogram.isPrime(5));
		Amitiprogram.display(arr);
		for(int i : arr)
			System.out.print(i + " ");
	}
}
