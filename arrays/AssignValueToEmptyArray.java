package arrays;

import java.util.Arrays;

public class AssignValueToEmptyArray {
	public static void main(String[] args) {
		int[] a = { 11, 22, 33, 44, 55, 66 };
		int[] b = new int[a.length];
		
		for (int i = 0; i < a.length; i++) {
			b[i] = a[i];
		}
		System.out.println("a array:" + Arrays.toString(b));
		System.out.println("b array:" + Arrays.toString(b));
	}
}