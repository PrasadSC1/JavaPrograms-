package listCollection;

import java.util.Vector;

public class VectorCol {

	public static void main(String[] args) {
		Vector v = new Vector();
		v.add(10);
		v.add(50);
		v.add(70);
		v.add("hi");
		v.add('Z');
		v.add(1, "Prasad");

		System.out.println("With vector:" + v.indexOf(10));
		System.out.println("With vector:" + v.size());
		System.out.println("With vector:" + v.remove(2));
		System.out.println("With vector:" + v);
	}
}