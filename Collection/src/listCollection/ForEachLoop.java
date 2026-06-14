package listCollection;

import java.util.ArrayList;

public class ForEachLoop {

	public static void main(String[] args) {

		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(100);
		list.add(200);
		list.add(300);
		list.add(400);
		list.add(500);

		// System.out.println(list);

		ArrayList<Integer> list1 = new ArrayList<Integer>();
		list1.add(10011);
		list1.add(1200);

		System.out.println(list);

		list.addAll(list1);
		System.out.println(list);
//************************************************************
		ArrayList<Integer> list2 = new ArrayList<Integer>();
		list2.addAll(list);
		list2.addAll(list1);

		System.out.println(list2);
//***********************************************************
		ArrayList<Integer> list3 = (ArrayList<Integer>) list.clone();
		System.out.println(list3);

	}
}