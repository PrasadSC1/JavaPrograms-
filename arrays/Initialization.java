package arrays;

public class Initialization {

	public static void main(String[] args) {

		int a[] = { 11, 6, 17, 8, 9, 34, 14 };

		System.out.println(guessWhat(a));
	}
	public static int guessWhat(int arr[]) {
		int x = 0;
		for (int element : arr) {
			x = x < element ? element : x;
		}
		return x;
	}
}