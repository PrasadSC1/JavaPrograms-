package new_batch;

public class StarPatter {
	public static void main(String[] args) {
		int a = 3;
		int b = 3;
		int temp = 0;
		for (int i = 1; i <= a; i++) {
			for (int j = 1; j <= b; j++) {
				if (temp >= j)
					System.out.print(" ");
				else System.out.print("*");
			}
			System.out.println();
			temp++;
		}
	}
}
