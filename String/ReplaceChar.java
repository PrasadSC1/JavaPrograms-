package String;

public class ReplaceChar {
	public static void main(String[] args) {
		String s1 = "HefShine";
		char oldChar = 'f';
		char newChar = 'p';
		String s2 = "";

		for (int i = 0; i < s1.length(); i++) {
			if (s1.charAt(i) == oldChar)
				s2 = s2 + newChar;
			else
				s2 = s2 + s1.charAt(i);
		}
		System.out.println(s2);
	}
}