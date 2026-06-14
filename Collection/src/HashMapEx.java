import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class HashMapEx {
	public static void main(String[] args) {
		Map<Integer, String> map = new LinkedHashMap<>();
		map.put(30, "Ram");
		map.put(10, "Sham");
		map.put(5, "am");
		map.put(7, "Ram");
		System.out.println(map);

		map.remove(5);
		System.out.println(map);
	}
}
