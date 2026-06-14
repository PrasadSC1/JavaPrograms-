package arrays;

public class LeaderEle {

	public static void main(String[] args) {
		int[] a = { 22, 88, 66, 11, 55, 33, 44 };
		System.out.print("Leader Elements are:");
		for (int i = 0; i < a.length; i++) {
			int cnt = 0;
			for (int j = i + 1; j < a.length; j++) {
				if (a[i] > a[j])
					continue;
				else {
					cnt++;
				//	break;
				}
			}
			if (cnt == 0)
				System.out.print(a[i] + " ");
		}
	}
}