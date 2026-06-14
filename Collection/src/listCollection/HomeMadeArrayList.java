package listCollection;

public class HomeMadeArrayList {

	private int a[] = new int[5];
	private int index = 0;

	public void add(int num) {
		if (index == a.length) {
			int[] b = new int[a.length * 2];
			for (int i = 0; i < a.length; i++) {
				b[i] = a[i];
			}
			a = b;
		}
		a[index++] = num;
	}
	public void print() {
		for (int i = 0; i < index; i++) {
			System.out.println(a[i]);
		}
	}
}