package arrays;

import java.util.LinkedHashMap;
import java.util.Map;

public class containsCnt {

	public static void main(String[] args) {
		int[] a = { 1, 1, 1, 1, 1, 1, 2, 2, 2, 3, 3, 6, 6, 6 };
		Map<Integer, Integer> map = new LinkedHashMap<Integer, Integer>();
//		for (int num : a) {
//			int value = map.getOrDefault(num, 0);
//			value++;
//			map.put(num, value);
//		}
		for (int num : a)
			map.put(num, map.getOrDefault(num, 0) + 1);
		System.out.println(map);
	}
}