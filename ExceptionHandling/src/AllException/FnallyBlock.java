package AllException;

public class FnallyBlock {

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5 };
		try {
			System.out.println(a[10]);
		} 
		catch (ArithmeticException e) 
		{
			System.out.println(a[2] / 0);
			System.out.println("Array is out of bound..");
		} 
		finally 
		{
			System.out.println("Exit..");
		}
	}
}