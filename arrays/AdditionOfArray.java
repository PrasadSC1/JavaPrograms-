package arrays;

import java.util.Arrays;

public class AdditionOfArray {

	public static void main(String[] args) {
		int a[] = { 10, 20, 30, 40, 50 };
		int sum = 0;
		sum = Arrays.stream(a).sum();
		System.out.println(sum);
		sum = 0;
		for (int i = 0; i < a.length; i++) {
			sum = sum + a[i];
		}
		System.out.println("Addition of elements in a array is:" + sum);
	}
}
