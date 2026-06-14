package String;

import java.util.Arrays;

public class NewVsLit {

	public static void main(String[] args) {
		//Using Literal
		String s2 = "Prasad";
		
		//Using New keyword
		String s1 = new String("Prasad");
		
		
		//String s3=s1.intern();
//		String[] s3=s2.split(" ");
//		System.out.println(Arrays.toString(s3));
		
		//using hashCode method - it point toward String Constant Pool object
		System.out.println(s1.hashCode());
		
		//using System.identityHashCode method - it point toward heap object
		System.out.println(System.identityHashCode(s1));
		
		//using identityHashCode Method
		System.out.println(s2);
		System.out.println(s2.hashCode());
	}
}