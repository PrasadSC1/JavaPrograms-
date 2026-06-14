package AllThreads;

class Obj1 {
	static synchronized void display() {
		for (int i = 0; i < 5; i++) {
			System.out.println(Thread.currentThread().getName() + " " + i);
		}
	}
}

class C extends Thread {
	@Override
	public void run() {
		Obj1.display();
	}
}

class D extends Thread {
	@Override
	public void run() {
		Obj1.display();
	}
}

public class StaticSyncronization {
	public static void main(String[] args) {
		C obj1 = new C();
		D obj2 = new D();
		obj1.start();
		obj2.start();
	}
}