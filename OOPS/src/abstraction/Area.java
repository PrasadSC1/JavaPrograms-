package abstraction;

public abstract class Area {

	abstract void calculateArea();

}

class RectangleArea extends Area {
	int length = 5;
	int breadth = 4;

	void calculateArea() {
		int area = length * breadth;
		System.out.println(area);
	}
}

class RectangleSquare extends Area {
	int side = 5;

	void calculateArea() {
		int area = side * side;
		System.out.println(area);
	}
}

class RectangleCircle extends Area {
	int r = 5;
	final double pi = 3.14;

	void calculateArea() {
		double area = pi * r * r;
		System.out.println(area);
	}
}