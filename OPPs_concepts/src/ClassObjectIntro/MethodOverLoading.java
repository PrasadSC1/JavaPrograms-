package ClassObjectIntro;

public class MethodOverLoading {

	int add(int a, int b) {
		return a + b;
	}

	int add(int a, int b, int c, int d, int e) {
		return a + b + c + d + e;
	}

	int add(int a, int b, int c) {
		return a + b + c;
	}

	int add(int a, int b, int c, int d) {
		return a + b + c + d;
	}

	public static void main(String[] args) {
		MethodOverLoading loading = new MethodOverLoading();
		int ans = loading.add(5, 10, 5, 5, 5);
		System.out.println(ans);
	}
}
