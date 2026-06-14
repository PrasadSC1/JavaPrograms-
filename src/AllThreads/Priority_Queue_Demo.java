package AllThreads;

//Java code to illustrate the use of comparator()
import java.util.Comparator;
import java.util.PriorityQueue;

class The_Comparator implements Comparator<String> {
	public int compare(String first_Str, String second_Str) {
		return second_Str.compareTo(first_Str);
	}
}

public class Priority_Queue_Demo {
	public static void main(String[] args) {
		Comparator c = new The_Comparator();
		PriorityQueue<String> queue = new PriorityQueue<String>(c);

		queue.add("G");
		queue.add("E");
		queue.add("E");
		queue.add("K");
		queue.add("S");
		queue.add("4");
		Comparator cs = queue.comparator();

		System.out.println("The elements with the highest priority element at front of queue" + "order:" + cs);
		while (!queue.isEmpty()) {
			System.out.print(" " + queue.poll());
		}
		System.out.println();
		System.out.println(c);
	}
}