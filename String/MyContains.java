package String;

public class MyContains {
	static boolean myStringContains(String s1, String s2) {

		for (int i = 0; i < s1.length(); i++) {
			int cnt = 0, j = i, k = 0;
			if (s1.charAt(i) == s2.charAt(0)) {

				while (j < i + s1.length() && k < s2.length()) {
					if (s1.charAt(j) == s2.charAt(k))
						cnt++;
					j++;
					k++;
				}
			}
			if (cnt == s2.length())
				return true;
		}
		return false;
	}
	public static void main(String[] args) {
		String s1 = "lkahdacgcbissbcd";
		String s2 = "abcd";

		boolean result = s1.contains(s2);
		System.out.println(result);

		boolean result2 = myStringContains(s1, s2);
		System.out.println(result2);
	}
}