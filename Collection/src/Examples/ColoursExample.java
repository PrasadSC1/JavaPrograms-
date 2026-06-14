package Examples;

import java.util.ArrayList;
import java.util.List;

public class ColoursExample {

	public static void main(String[] args) {
		List list = new ArrayList();

		list.add("Red");
		list.add("Yellow");
		list.add("Green");
		list.add("White");
		System.out.println(list);

		list.addFirst("Black");
		System.out.println(list);

		list.remove(3);
		System.out.println(list);

		List list2 = list;
		System.out.println(list2);
	}
}