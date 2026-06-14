package Inheritance;

public class Perimeter {

	void peri(int side) {
		//perimeter of square 4*side
		int peri = 4*side;
		System.out.println("perimeter of spuare:"+peri);	
	}
	void peri(int length , int breadth) {
		System.out.println("perimeter of rectangle:"+2*(length + breadth));
	}
	void peri(int side1,int side2,int side3){
		System.out.println("perimeter of triangle:"+side1+side2+side3);
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Perimeter p = new Perimeter();
		p.peri(4);
		p.peri(5, 4);
		p.peri(4, 5, 6);
	}
}