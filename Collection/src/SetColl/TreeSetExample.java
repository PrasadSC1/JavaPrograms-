package SetColl;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.TreeSet;

public class TreeSetExample {

	public static void main(String[] args) {
		TreeSet t = new TreeSet();
		t.add(102);
		t.add(103);
		t.add(106);
		t.add(108);
		t.add(104);
		t.add(105);
		t.add(107);

		System.out.println(t);
//write a program to add the all the elements of 
		// the specified treeset to nother treeset
		TreeSet t1 = new TreeSet();
		t1.addAll(t);
		System.out.println(t1);

// write a program to create a reverse order view of elements
		System.out.println(t1.reversed());
		// way 2
		System.out.println(t1.descendingSet());

//write a program to get the first and last element in a treeset
		System.out.println(t.first());
		System.out.println(t.last());
		
//write a program to clone a tree set to another treeset
		TreeSet t2=(TreeSet) t1.clone();
		System.out.println(t2);
		
//write a program to get the number of elements in a tree set
		int a =t.size();
		System.out.println(a);
		
//write a program to retrive and remove the first elemet of the tree set
		System.out.println(t.remove(t.first()));
		System.out.println(t);
		
//write a program to retrive and remove the last element of the tree set
		System.out.println(t.remove(t.last()));
		System.out.println(t);
		
//write a program to remove a given element from a tree set
		t.remove(104);
		System.out.println(t);
		
//write a program to convert a hash set into a arraylist
		HashSet hs = new HashSet();

		hs.add(1010);
		hs.add(50);
		hs.add(12);
		hs.add("abc");
		hs.add(10.010);
		hs.add(null);
		
		ArrayList arr=new ArrayList();
		arr.addAll(hs);
		System.out.println(arr);
	}
}