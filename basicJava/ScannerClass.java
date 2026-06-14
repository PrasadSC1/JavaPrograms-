package basicJava;

import java.util.Scanner;
public class ScannerClass {
    public static void main(String[]args){
        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter your name:");
        // String Name = sc.next();

        // System.out.print("Enter your age:");
        // int Age = sc.nextInt();

        // System.out.println("Hii,My name is "+Name+"My age is "+Age);

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter byte number :");
        byte num1 = sc.nextByte();
        System.out.println(num1);
        
        System.out.print("Enter short number :");
        short num2 = sc.nextShort();
        System.out.println(num2);
        // int Addition = num1 + num2;
        // System.out.print("Addition of two numbers :");
        
        System.out.print("Enter int number :");
        int num3 = sc.nextInt();
        System.out.println(num3);

        System.out.print("Enter long number :");
        long num4 = sc.nextLong();
        System.out.println(num4);

        System.out.print("Enter float number :");
        float num5 = sc.nextFloat();
        System.out.println(num5);

        System.out.print("Enter double number :");
        double num6 = sc.nextDouble();
        System.out.println(num6);

        System.out.print("Enter boolean choice :");
        boolean num7 = sc.nextBoolean();
        System.out.println(num7);

        System.out.print("Enter character :");
        char num8 = sc.next().charAt(0);
        System.out.println(num8);

        sc.close();   
    }
}