package String;

import java.util.Arrays;
import java.util.Iterator;

public class MethodsOfString {
	public static int myCompareTo(String s1, String s2) {

		if (s1.length() == s2.length()) {
			int min = 0;
			if (s1.length() < s2.length()) {
				min = s1.length();
			} else
				min = s2.length();
			for (int i = 0; i < min; i++) {
				if (s1.charAt(i) == s2.charAt(i)) {
					continue;
				} else {
					return s1.length() - s2.length();
				}
			}
		}
		return s1.length() - s2.length();
	}
 
	public static void main(String[] args) {
////	compairs two strings and prints a difference of Ascii value

		 String s1 = "AbC";
		 String s2 = "abc";
		int compare = s1.compareTo(s2);
		System.out.println(compare);
//		int result1 = myCompareTo(s1, s2);
//		System.out.println(result1);
//		int result2=myCompairToEgnorCase(s1,s2);
//		System.out.println(result2);

		// String s1 = " Prasad Chinchkar ";
//
//		// Attach two Strings
		// String s2 = s1.concat("Prasad");
//		System.out.println(s2);
//
//		// Character at given index
//		System.out.println("Character at:" + s1.charAt(1));
//
//		// Ascii code of index
//		int codePoint = s1.codePointAt(2);
//		System.out.println(codePoint);
//
//		// contains a given string or not
//		boolean contain = s1.contains("sad");
//		System.out.println(contain);
//		
//		// index of last string found
//		int lastIndex=s1.lastIndexOf("sad");
//		System.out.println(lastIndex);
//		
//		// index of first string found
//		int firstIndex=s1.indexOf("Pra");
//		System.out.println(firstIndex);
//		
		// Strings are equal or not
//		boolean equals=s1.equals("Prasad");
//		System.out.println(equals);
//		
//		//Given string is starts with or not
//		boolean startsWith=s1.startsWith("Pra");
//		System.out.println(startsWith);
//		
//		//Given string is ends with or not
//		boolean endsWith=s1.endsWith("sad");
//		System.out.println(endsWith);
//		
//		//Splits a string from 'a'
//		String [] split=s1.split("a");
//		System.out.println(Arrays.toString(split));

//		//replaces 'a' with 'r'
//		String s3=s1.replace("a","r");
//		System.out.println(s3);
//		
//		//prints a length of a array
//		int length=s1.length();
//		System.out.println(length);
//		
//		//string is blank or not(it counts spaces)
//		boolean Blank=s1.isBlank();
//		System.out.println(Blank);
//		
//		//string is empty or not
//		boolean empty=s1.isEmpty();
//		System.out.println(empty);
//				
////		compairs two strings and prints a difference of Ascii value

//		//It removes a spaces from starting and and ending
//		String trim =s1.trim();
//		System.out.println(trim);
//		
//		//convert a uppercase string to lowercase
//		String lowercase=s1.toLowerCase();
//		System.out.println(lowercase);
//		
//// convert a uppercase string to uppercase
//		String uppercase=s1.toUpperCase();
//		System.out.println(uppercase);
//		
//		//(a,0,2)in this a is a string name '0' is a starting index of string from
//		// where we want to copy a string and '3' is a how many char to be copy  
//		char[] a = { '1', '2', '3' };
//		String str = String.copyValueOf(a, 0, 2);
//		System.out.println(str);

//		String s = "Prasad";
//		char[] arr = new char[s.length()];
//		for (int i = 0; i < s.length(); i++) {
//			arr[i] = s.charAt(i);
//		}
//		System.out.println(Arrays.toString(arr));

//		String s ="null";
//		int a = s.length();
//		System.out.println(a);

//		//("world",7) it checks a string is present in a given 
//		//string or not starting with index 7
//		String s="Hello world world";
//		int a = s.indexOf("world",7);
//		System.out.println(a);

//		String s ="Prasad";
//		int a = s.indexOf('r',0);
//		System.out.println(a);

//		String s = "Prasad";
		// way 1
//		s.indexOf(s);
//		for (int i = 0; i < s.length(); i++) {
//			String s1=s.substring(i,i+1)+s.substring(i,i+1);
//			System.out.print(s1);
//		}
		// way 2
//		String s2 = "";
//		for (int i = 0; i < s.length(); i++) {
//			char ch = s.charAt(i);
//			s2 = s2 + ch + ch;
//		}
//		System.out.println(s2);

//		String s = "PrasadChinchkar";
//		String s1= s.substring(6);
//		String s2=s.substring(0,s.length());
//		System.out.println(s1);
//		System.out.println(s2);
//		
//		String s = "ABC";
//		if (s.matches("[0-9]+"))
//			System.out.println("Only digits");
//		else if(s.matches("[a-z]+")||s.matches("[A-Z]+"))
//			System.out.println("only Char ");
//		else System.out.println("Both char and digits");

//		String s = "abc123";
//		int sum = 0;
//		char[] c = s.toCharArray();
//
//		for (int i = 0; i < s.length(); i++) {
//			if (Character.isDigit(c[i])) {
//				sum += Character.getNumericValue(c[i]);
//			}
//		}
//		System.out.println(sum);

//		String s = "Prasad";
//		String new_str = s.replace('a', 'f');
//		System.out.println(new_str);

//		String s1="Prasad";
//		String s2="Prasad";	
//		if(s1.equals(s2))
//			System.out.println("Same");
//		else System.out.println("Not Same");
//		
//		System.out.println(s1.concat(s2));

//		String s = "prasada";
//		int a = s.lastIndexOf('a');
//		System.out.println(a);
//
//		int c = s.lastIndexOf("sad");
//		System.out.println(c);
//		
//		int b = s.lastIndexOf('a', 4);//check upto index 4
//		System.out.println(b);
//		
//		int d = s.lastIndexOf("da",6);//
//		System.out.println(d);

//		String s1="Prasad";
//		String s2="sad";
//		
//		System.out.println(s1.endsWith(s2));

//		String s1="987654321azxbc";
//		char ch[]=s1.toCharArray();
//		Arrays.sort(ch);
//		String s2=new String(ch);
//		System.out.println(s2);

//		String s1="Good Morning";
//		String s2=s1.replaceAll(" ","");
//		System.out.println(s2);

//		String s1="AbC";
//		String s2="aBc";
//		int compare = s1.compareToIgnoreCase(s2);
//		System.out.println("with method " + compare);

		// String s1="you all are very very good students";
//		String [] rev=s1.split(" ");
//		String newStr="";
//		
//		for (int i = rev.length-1; i>=0; i--) {
//				newStr=newStr+rev[i]+" ";			
//		}
//		System.out.println(newStr);
//		String [] s2=s1.split("");
//		String newStr1="";
//		
//		for (int i = s2.length-1; i>=0; i--) {
//				newStr1=newStr1+s2[i];			
//		}
//		System.out.println(newStr1);

//		String s1="Prasad";
//		String s2="";
//		for (int i = s1.length()-1; i >=0; i--) {
//			s2=s2+s1.charAt(i);
//		}
//		System.out.println(s2);

		// String s1 = "Hello World";
//		int index = 0;
//		char[] ch = s1.toCharArray();
//		for (int i = 0; i < ch.length; i++) {
//			if (i == index)
//				System.out.print(ch[i]);
//		}
//		if (index >= ch.length) {
//			System.out.println("index not found");
//		}
//
//		for (int i = 0; i < s1.length(); i++) {
//			System.out.println(i + " " + s1.charAt(i));
//		}
		
		
//		String s1 = "abc123";
//		int cnt = 0;
//		for (int i = 0; i < s1.length(); i++) {
//			if (s1.charAt(i) >= '0' && s1.charAt(i) <= '9') {
//				System.out.print(s1.charAt(i));
//			} else
//				cnt++;
//		}
//		if (cnt == s1.length()) {
//			System.out.println("String does not contains Digits");
//		}
		
		
	}
}