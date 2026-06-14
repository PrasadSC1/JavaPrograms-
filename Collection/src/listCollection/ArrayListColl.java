package listCollection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Vector;

public class ArrayListColl {
	public static void main(String[] args) throws InterruptedException {
		List<Integer> list = new ArrayList<>();

		Runnable task = () -> {
			for (int i = 0; i < 10; i++) {
				list.add(i);
				System.out.println(Thread.currentThread().getName() + "::" + list);
			}
		};

		Thread t1 = new Thread(task);
		Thread t2 = new Thread(task);

		t1.start();
		t2.start();

		t1.join();
		t2.join();

		System.out.println("Expected size: 2000");
		System.out.println("Actual size: " + list.size());

//		ArrayList list = new ArrayList();
//		list.add(10);
//		list.add(50);
//		list.add(10);
//		list.add("hi");
//		list.add("Z");
//
//		list.remove(1);
//		list.add(1, "Prasad");
//		System.out.println(list);

//		System.out.println(list);
//		System.out.println(list.indexOf("Prasad"));
//		System.out.println(list.size());
//		System.out.println(list.remove(2));
//		System.out.println(list);
//		System.out.println(list.remove(3));
//		System.out.println(list);
//		Collections.reverse(list);
//		System.out.println(list);
//		System.out.println(list.reversed());

//		for (int i = 0; i < list.size(); i++) {
//			System.out.print(list.get(i) + " ");
//		}

	}
}