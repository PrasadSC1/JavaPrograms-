package listCollection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

public class LinkedListExam {

	public static void main(String[] args) {

		LinkedList dd = new LinkedList();
		dd.offerFirst(11);
		dd.offerLast(99);
		dd.offer(55);
		dd.add(5);
		dd.add(565);
		dd.add(554);
		dd.add(51);

		//System.out.println(dd);

		// write a program to insert the specified element at the front of the linked
		// list2

//		dd.addFirst(00);
//		System.out.println(dd);

		// write a programm to inset some elements at specified position into a linked
		// list

		LinkedList dd1 = new LinkedList();
//		dd.addAll(0, dd1);
//		System.out.println(dd);

		// write a programm to get the first and and last occrunce of the specified
		// element in a linked list

//		dd.getFirst();
//		dd.getLast();
//		System.out.println(dd.getFirst() + " " + dd.getLast());
//
//		// write a programm to display the elements and their positions in a linked list
//
//		for (int i = 0; i < dd.size(); i++) {
//			System.out.println(i + " " + dd.get(i));
//		}
//
//		// write a program to remove specified a element from linked lis
//
////				System.out.println(dd.remove(5));
//
//		// write a program to remove first and last element
//
//		System.out.println(dd.removeFirst() + " " + dd.removeLast());
//		System.out.println(dd);
//
//		// write a programm to remove all element from linked list
//
////				dd.removeAll();
//		System.out.println(dd);
//
//		// join to linked list
//		dd.addAll(dd1);
//		System.out.println(dd);

		// write a programm to clone linked list

		LinkedList l1 = new LinkedList();
		l1=(LinkedList) dd.clone();
		System.out.println(dd);
		System.out.println(l1);
//
//		// write a prograamm to remove an return first element of a linked list
//		System.out.println(dd.removeFirst());
//		System.out.println(dd);
//
//		// write a programm to retrive but does not return the first element of
//		// linkedlist
//
//		System.out.println(dd.element());
//
//		// write a programm to retrive but does not remove the last element of linked
//		// list
//
//		System.out.println(dd.getLast());
//
//		// write a program to check if a particular element exists in a linkedlist
//
//		System.out.println(dd.contains(44));
//
//		// write a program to replace the specific element in linkedlist
//
//		System.out.println(dd.set(1, 90));
//
//		// write a program to remove the third element from an array list

		ArrayList ii = new ArrayList();
		ii.add(88);
		ii.add(48);
		ii.add(68);
		ii.add(78);
//		System.out.println(ii);
//		System.out.println(ii.remove(3));
//
		// write a program to reverse the array list
//		System.out.println(ii);
//		Collections.reverse(ii);
//		System.out.println(ii);
//		System.out.println(ii.reversed());

	}
}