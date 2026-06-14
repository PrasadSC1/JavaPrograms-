package ClassObjectIntro;

public class Subtraction extends Multiplication {

	int sub(int a, int b) {
		return a - b;
	}

	int sub(int a, int b, int c, int d) {
		return a - b - c - d;
	}

	int sub(int a, int b, int c) {
		return a - b - c;
	}

	public static void main(String[] args) {
		Subtraction Loading = new Subtraction();
		int ans = Loading.sub(10, 5, 3);
		System.out.println("Loading.");
		
		
		Multiplication multiplication=new Multiplication();
		System.out.println(multiplication.id1);
	}

}
