package MapingColl;

import java.security.KeyStore.Entry;
import java.util.*;

public class MyClass {

	private static Set<Entry> entrySet;

	public static void main(String[] args) {
		HashMap<Integer, String> map = new HashMap<Integer, String>();
		map.put(1, "Red");
		map.put(2, "Green");
		map.put(33, "Black");
		map.put(40, "White");
		map.put(51, "Blue");
		HashMap<Integer, String> map1 = new HashMap<Integer, String>();
		myCode(map, map1);
	}

	public static void myCode(HashMap<Integer, String> map, HashMap<Integer, String> map1) {
		map1.putAll(map);
		System.out.println(map1);
	}
}