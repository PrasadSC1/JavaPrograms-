package arrays;

import java.util.Arrays;

public class InsertionSort {

	public static void main(String[] args) {
		int[] a = { 22, 44, 55, 11, 33, 66 };
		for (int i = 0; i < a.length; i++) {

			int min = a[i];
			int j = i - 1;
			while (j >= 0) {
				if (a[j] > min) {
					a[j + 1] = a[j];
				} else
					break;
				j--;
			}
			a[j + 1] = min;
		}
		System.out.println(Arrays.toString(a));
	}
}