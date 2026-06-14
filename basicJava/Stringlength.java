package basicJava;

import java.util.Scanner;
public class Stringlength {

    public static void main(String[] args) {
    
            System.out.println("================================");
            System.out.print("Enter your string");
            Scanner sc=new Scanner(System.in);
            String str = sc.nextLine();
            int length = str.length();
            System.out.print("Enter your integer");
            Scanner sch=new Scanner(System.in); 
            int a = sch.nextInt();
            
            if(a<=999 && length<11) {
                System.out.print(str);
                System.out.println(a);
            }
            System.out.println("================================");
            sc.close();

            sch.close();
         }
}