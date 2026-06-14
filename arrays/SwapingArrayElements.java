package arrays;

import java.util.Arrays;

public class SwapingArrayElements {
	public static void main(String[] args) {

		int[] a = { 44, 22, 66, 11, 55, 33 };
		int start = 0;
		int end = a.length - 1;
		System.out.println("Before swapping:" + Arrays.toString(a));
		while (start <= end) {

			int temp = a[start];
			a[start] = a[end];
			a[end] = temp;

			start++;
			end--;
		}
		System.out.println("After swapping:" + Arrays.toString(a));
	}
}