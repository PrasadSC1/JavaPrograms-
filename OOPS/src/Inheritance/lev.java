package Inheritance;

class Fibonacy {
	void CalFibo() {
		int a = 0, b = 1, n = 10;

		for (int i = 3; i <= n; i++) {
			int c = a + b;
			System.out.println(c);
			a = b;
			b = c;
		}
	}
}

class Prime extends Fibonacy {

	void CalPrime() {
		int num = 100;
		int cnt = 0;

		for (int i = 1; i <= num; i++) {
			if (num % i == 0) {
				cnt++;
			}
		}
		if (cnt == 2) {
			System.out.println("prime number");
		} else

			System.out.println("not a prime number");
	}
}

class EvenOdd extends Prime {
	void CalEvenOdd() {

		int num1 = 1, num2 = 100;
		for (int i = num1; i <= num2; i++) {

			if (i % 2 == 0) {
				System.out.println(i);
			}
		}
		System.out.println("odd numbers:");
		for (int i = num1; i <= num2; i++) {

			if (i % 2 != 0) {
				System.out.println(i);
			}
		}
	}
}

public class lev {
	public static void main(String[] args) {
		EvenOdd ob = new EvenOdd();

		ob.CalFibo();
		ob.CalPrime();
	}
}