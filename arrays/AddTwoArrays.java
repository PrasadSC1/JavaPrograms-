package arrays;

import java.util.Arrays;
import java.util.stream.Stream;

public class AddTwoArrays {

	public static void main(String[] args) {
		Character[] s1 = { 'a', 'b', 'c', 'd' };
		Character[] s2 = { 'w', 'x', 'y', 'z' };
		char[] s3 = new char[s1.length + s2.length];
		int index = 0;
		for (int i = 0; i < Math.max(s1.length, s2.length); i++) {
			if (i < s1.length) {
				s3[index++] = s1[i];
			}
			if (i < s2.length) {
				s3[index++] = s2[i];
			}
		}
		System.out.println(Arrays.toString(s3));
		Stream<Character> stream = Arrays.stream(s1);
		Stream<Character> stream1 = Arrays.stream(s2);

	}
}