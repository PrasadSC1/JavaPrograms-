package String;

public class DecendingSort {

	public static void main(String[] args) {
		String s1 = "You al r very good students";
		String[] sa = s1.split(" ");

		for (int i = 0; i < sa.length; i++) {
			for (int j = i + 1; j < sa.length; j++) {
				if (sa[i].length() > sa[j].length()) {
					String temp = sa[i];
					sa[i] = sa[j];
					sa[j] = temp;
				}
			}
		}
		for (int i = 0; i < sa.length; i++) {
			System.out.print(sa[i] + " ");
		}
		
	}
}