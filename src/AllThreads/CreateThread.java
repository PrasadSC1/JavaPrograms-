package AllThreads;

class DemoThread extends Thread {
	 
	public void run() {							//runing state
		for (int i = 0; i < 7; i++) {
			try {
				Thread.sleep(2300);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(Thread.currentThread().getName());
		}
	}
}
public class CreateThread {

	public static void main(String[] args) {
		DemoThread t1 = new DemoThread(); 		// new state
		//thread --registration formalities		// ready state
		t1.start();
		for (int i = 0; i < 7; i++) {
			try {
				Thread.sleep(1300);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(Thread.currentThread().getName());
		}
	}
}