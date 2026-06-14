package SetColl;

import java.util.HashSet;
import java.util.Iterator;
import java.util.TreeSet;

public class HashSetColl {

	public static void main(String[] args) {
		HashSet<Integer> hs = new HashSet();

		hs.add(1010);
		hs.add(50);
		hs.add(12);
		// hs.add("abc");
		// hs.add(10.010);
		// hs.add(null);

		TreeSet<Integer> ts = new TreeSet<>(hs);
		Iterator i = hs.iterator();
		while (i.hasNext()) {
			ts.add((Integer) i.next());
		}
//		System.out.println(ts);
		// System.out.println(hs);

//write a program to test a hashset is empty or not 
		// System.out.println(hs.isEmpty());

//Write a program to clone a hash set
		HashSet hs1 = new HashSet();
		hs1.addAll(hs);
//		System.out.println(hs1);

//write a program to append the specified element to 
//the end of the hash set
		hs.add(10);

//write a program to compare two hash set
		System.out.println(hs.equals(hs1));

//write a program to get the number of elements in a hash set
		System.out.println(hs.size());

//write a program to remove all the elements from a hash set
		hs1.removeAll(hs1);
		System.out.println(hs1);
		System.out.println(hs.iterator());
		System.out.println(hs);
		hs.remove(1);
		System.out.println(hs);

	}
}