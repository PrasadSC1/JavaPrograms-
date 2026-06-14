package arrays;

import java.util.Arrays;

public class SelectionSort {

	public static void main(String[] args) {
		int a[] = { 11, 33, 50, 44, 33, 66, 10 };

		for (int i = 0; i < a.length; i++) {
			int min = a[i];
			int index = i;
			for (int j = i; j < a.length; j++) {
				if (a[j] < min) {
					min = a[j];
					index = j;
				}
			}
			int temp = a[i];
			a[i] = a[index];
			a[index] = temp;
		}
		System.out.println(Arrays.toString(a));
	}
}