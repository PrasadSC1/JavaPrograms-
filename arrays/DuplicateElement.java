package arrays;

import java.util.Arrays;

public class DuplicateElement {

	public static void main(String[] args) {
		int uniqueEle = 0;

		int a[] = { 11, 33, 50, 44, 33, 66, 11 };
		for (int i = 0; i < a.length; i++) {
			int cnt = 0;
			for (int j = 0; j < i; j++) {
				if (a[i] == a[j])
					cnt++;
			}
			if (cnt == 0)
				uniqueEle++;
		}
		int[] b = new int[uniqueEle];
		int index = 0;
		System.out.println(uniqueEle);
		for (int i = 0; i < a.length; i++) {
			int cnt = 0;
			for (int j = 0; j < i; j++) {
				if (a[i] == a[j])
					cnt++;
			}
			if (cnt == 0) {
				b[index] = a[i];
				index++;
			}
		}
		System.out.println(Arrays.toString(b));
	}
}