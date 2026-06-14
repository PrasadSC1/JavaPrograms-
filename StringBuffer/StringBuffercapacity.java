package StringBuffer;

public class StringBuffercapacity {

	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer("Prasadd");
		StringBuffer sb1 = new StringBuffer("Prasadd");
		System.out.println(sb.equals(sb1));
		System.out.println(sb);

		int a = sb.capacity();
		System.out.println(a);
		sb = sb.append(" Chinchkar I have done B.Tech CSE");
		System.out.println(sb.length());
		System.out.println(sb);
		int b = sb.capacity();
		System.out.println(b);

		sb.delete(19, 30);
		System.out.println(sb);

		sb.reverse();
		System.out.println(sb);
		
	}
}