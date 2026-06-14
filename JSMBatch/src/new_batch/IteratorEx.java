package new_batch;

import java.util.Iterator;
import java.util.LinkedList;

public class IteratorEx {
	public static void main(String[] args) {
		LinkedList linkedList = new LinkedList();
		linkedList.add(10);
		linkedList.add(20);
		linkedList.add(30);
		linkedList.add(40);
		linkedList.add(50);
		linkedList.add(60);
		System.out.println(linkedList);

		Iterator i = linkedList.iterator();
//		i.next();// element
//		i.hasNext(); // is element present

		while (i.hasNext()) {
			System.out.println(i.next());
		}
	}
}
