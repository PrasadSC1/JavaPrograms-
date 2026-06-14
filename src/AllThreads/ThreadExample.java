package AllThreads;

class Pell extends Thread {
	@Override
	public void run() {
		int n = 10;
		int a = 0;
		int b = 1;
		System.out.println("Next Pell num : " + a);
		System.out.println("Next Pell num : " + b);

		for (int i = 3; i <= n; i++) {
			int c = a + 2 * b;
			System.out.println("Next Pell num : " + c);
			a = b;
			b = c;
		}
	}
}

class Fibo extends Thread {
	@Override
	public void run() {
		int n = 15;
		int a = 0;
		int b = 1;
		int c = 0;
		System.out.println("Next Fibo num : " + a);
		System.out.println("Next Fibo num : " + b);

		for (int i = 1; i <= n; i++) {
			c = a + b;
			System.out.println("Next Fibo num : " + c);
			a = b;
			b = c;
		}
	}
}

public class ThreadExample {

	public static void main(String[] args) {
		Pell p = new Pell();
		p.start();

		Fibo f = new Fibo();
		f.start();
	}

}
