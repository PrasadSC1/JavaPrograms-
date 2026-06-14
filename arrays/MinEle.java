package arrays;

public class MinEle {

	public static void main(String[] args) {
		int a[] = { 11, 33, 50, 44, 33, 66, 10 };
		int min = a[0];
		int index = 0;
		for (int i = 0; i < a.length; i++) {
			if (a[i] < min) {
				min = a[i];
				index = i;
			}
		}
		System.out.println("Min number is:" + min);
		System.out.println("Index of min number:" + index);
	}
}