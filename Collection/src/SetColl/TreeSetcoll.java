package SetColl;
import java.util.HashSet;
import java.util.Iterator;
import java.util.TreeSet;

public class TreeSetcoll {
	public static void main(String[] args) {
		TreeSet t=new TreeSet();
		t.add(102);
		t.add(103);
		t.add(106);
		t.add(108);
		t.add(104);
		t.add(105);
		
		t.add(107);
//		t.reversed();
		TreeSet t1=new TreeSet();
		t1.addAll(t.reversed());
		System.out.println(t1.add(t.reversed()));
//		System.out.println(t.reversed());
//		System.out.println(t);
//		System.out.println("remove 1");
//		Iterator<String>iterator=t.iterator();	
		
//		System.out.println(t);
//		System.out.println(t.first());
//		System.out.println(t.last());
//		Integer a=(Integer) t.pollFirst();
//		
//		
//		System.out.println("HeadSet:"+t.headSet(105));
//		System.out.println("TailSet:"+t.tailSet(106));
//		System.out.println("SubSet:"+t.subSet(104, 108));
//		
//		TreeSet ts=new TreeSet();
//		ts=(TreeSet) t.clone();
//		System.out.println(ts);
		
	}
}