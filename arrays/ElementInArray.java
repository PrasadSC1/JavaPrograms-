package arrays;

public class ElementInArray {

	public static void main(String[] args) {
		int a[] = { 10, 20, 30, 40, 50 };
		int b[] = { 10, 20, 30, 40, 50 };
		int cnt = 0;

		if (a.length == b.length) {
			for (int i = 0; i < a.length; i++) {
				if (a[i] == b[i])
					cnt++;
			}
			if (a.length == cnt)
				System.out.println("Given arrays are equal");
			else
				System.out.println("Given arrays are not equal");
		} else
			System.out.println("Array size is not same");
	}
}