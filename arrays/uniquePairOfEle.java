package arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class uniquePairOfEle {

	public static void main(String[] args) {
		int[] a = { 1, 1, 2 };
		// Using a HashSet to filter unique elements
		Set<Integer> uniqueSet = new HashSet<>();
		for (int num : a) {
			uniqueSet.add(num);
		}
		// Converting the Set back to an array
		int[] b = new int[uniqueSet.size()];
		int index = 0;
		for (int num : uniqueSet) {
			b[index++] = num;
		}
		System.out.println("Unique elements: " + Arrays.toString(b));
		// Generating and printing pairs
		System.out.println("Unique pairs:");
		for (int i = 0; i < b.length; i++) {
			for (int j = i + 1; j < b.length; j++) {
				System.out.println(b[i] + " " + b[j]);
			}
		}
	}
}