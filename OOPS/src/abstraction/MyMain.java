package abstraction;

public class MyMain {

	public static void main(String[] args) {
		RectangleArea rec=new RectangleArea();
		rec.calculateArea();
		
		RectangleSquare sq=new RectangleSquare();
		sq.calculateArea();
		
		RectangleCircle cir=new RectangleCircle();
		cir.calculateArea();
	}
}