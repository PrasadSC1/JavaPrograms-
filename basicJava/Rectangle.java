package basicJava;

import java.util.*;

public class Rectangle {
	public static void main(String[] args) {
		String str = "abcaba";
		Map<Character, Integer> charFreqMap = new HashMap<>();

		// Populate the HashMap with character frequencies
		for (char c : str.toCharArray()) {
			charFreqMap.put(c, charFreqMap.getOrDefault(c, 0) + 1);
		}
		System.out.println(charFreqMap);
	}
}