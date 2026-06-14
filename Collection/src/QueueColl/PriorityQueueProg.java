package QueueColl;

import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueProg {

	public static void main(String[] args) {

		Queue<Integer> pq = new PriorityQueue<Integer>();
		pq.add(11);
		pq.add(9);
		pq.add(4);
		pq.add(15);
		pq.add(2);
		pq.add(21);
		pq.add(10);
		pq.offer(50);
		System.out.println(pq);
		System.out.println(pq.poll());
		System.out.println(pq);
	}
}