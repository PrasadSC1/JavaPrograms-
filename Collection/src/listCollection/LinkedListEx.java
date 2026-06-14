package listCollection;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.TreeSet;

public class LinkedListEx {

	public static void main(String[] args) {
		LinkedList list = new LinkedList();

		list.add(10);
//		list.add("abc");
		list.add(20);
//		list.add(50.116);
//		list.add(null);
		list.add(1110);
		list.add(10);

		System.out.println(list);
		System.out.println(list.pop());

		TreeSet treeSet = new TreeSet();
		treeSet.addAll(list);

		System.out.println(treeSet);
//		System.out.println(list.getFirst());
//		System.out.println(list.getLast());
//		System.out.println(list.indexOf("abc"));
//		list.removeFirst();
//		list.removeLast();

//		LinkedList list1 = new LinkedList();
//		list1.addAll(list);
//		
//		ArrayList l = new ArrayList();
//		l.addAll(list);
//		System.out.println(l);
//		System.out.println(list);
//		System.out.println(list.contains(10));
//		System.out.println(list.size());
//		System.out.println(list.isEmpty());
//		System.out.println(list.pollFirst());
//		System.out.println(list.pop());
//		list.push(null);
//		System.out.println(list);
//		
//		list.clear();
//		System.out.println(list);

		// System.out.println(list.equals(list1));

	}
}