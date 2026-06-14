package baseopackege;

public class Sample {
	int id = 1;

	void display() {
		System.out.println(id);
	}

	public static void main(String[] args) {
		Sample sample = new Sample();
		System.out.println(sample.id);
	}
}
