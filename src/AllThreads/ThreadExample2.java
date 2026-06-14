package AllThreads;

class Table extends Thread{
	@Override
	public void run() {
		int n=5;
		for (int i = 1; i <=10; i++) {
			System.out.println(i*n);
		}
	}
}
class Palendrome extends Thread{
	@Override
	public void run() {
		int num = 1232;
		int temp = num;
		int revNumber = 0;

		while (num > 0) {
			int digit = num % 10;
			revNumber = revNumber * 10 + digit;
			num = num / 10;
		}
		if(temp==revNumber) {
			System.out.println("Palendrome Number");
		}
		else System.out.println("Not Palendrome");
	}
}
class Prime extends Thread{
	@Override
	public void run() {
		int num = 11;
		int cnt = 0;

		for (int i = 1; i <= num; i++) {
			if (num % i == 0) {
				cnt++;
			}
		}
		if(cnt==2) {
			System.out.println("prime");
		}
	}
}
class HarshadNum extends Thread{
	@Override
	public void run() {
		int num = 170;
		int temp = num;

		int sum = 0;

		while (num > 0) {
			int rem = num % 10;
			sum = sum + rem;
			num = num / 10;

		}
		if (temp % sum == 0) {
			System.out.println("Harshad Number");
		} else {
			System.out.println("not Harshad Number");
		}
	}
}
public class ThreadExample2 {

	public static void main(String[] args) {
		Table t=new Table();
		t.start();

		Palendrome p=new Palendrome();
		p.start();
		
		Prime pri=new Prime();
		pri.start();
		
		HarshadNum h=new HarshadNum();
		h.start();
	}
}