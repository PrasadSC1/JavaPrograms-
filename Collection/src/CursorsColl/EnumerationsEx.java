package CursorsColl;

import java.util.Enumeration;
import java.util.Vector;

public class EnumerationsEx {

	public static void main(String[] args) {
		Vector v = new Vector();
		for (int i = 0; i <= 10; i++) {
			v.addElement(i);
		}
		System.out.println(v);
		Enumeration<Integer> e = v.elements();
		while (e.hasMoreElements()) {
			int i = e.nextElement();
			if (i % 2 == 0) {
				System.out.println(i);
			}
		}
	}
}