package arrays;

public class SumOfSubArray {
	public static void main(String[] args) {

		int[] arr = { 3, 4, -7, 1, 3, 3, 1, -4 };
		int target = 7;

		for (int i = 0; i < arr.length; i++) {
			int temp = 0;
			for (int j = i; j < arr.length; j++) {
				temp += arr[j];
				if (temp == target) {
					for (int k = i; k <= j; k++) {
						System.out.print(arr[k] + " ");
					}
					System.out.println();
				}
			}
		}
	}
}