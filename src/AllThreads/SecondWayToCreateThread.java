package AllThreads;

class A1 implements Runnable {
	@Override
	public void run() {
		System.out.println(Thread.currentThread().getName() + "  T1:  " + Thread.currentThread().getPriority());
		for (int i = 0; i < 5; i++) {
			System.out.println(Thread.currentThread().getName());
		}
	}
}
public class SecondWayToCreateThread {

	public static void main(String[] args) {
		A1 ob1 = new A1();
		Thread t1 = new Thread(ob1);
		t1.setName("T1");
		System.out.println(t1.getName() + "  " + t1.isDaemon());
		t1.setDaemon(true);
		t1.setPriority(10);
		t1.start();

		System.out.println(Thread.currentThread().getName() + " " + t1.currentThread().getPriority());
		for (int i = 0; i < 5; i++) {
			System.out.println(Thread.currentThread().getName());
		}
	}
}