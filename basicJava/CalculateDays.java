package basicJava;

import java.util.*;

public class CalculateDays {
    public static void main(String[]args){
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Days = ");
        int days = sc.nextInt();

        int year = days / 365;
        System.out.println("Year = "+year);

        int rem1 = days % 365;

        int month = rem1 / 30;
        System.out.println("month = "+month);

        int rem2 = rem1 % 30;

        int week = rem2 / 7;
        System.out.println("week = "+week);

        int day = rem2 % 7;
        System.out.println("days = "+day);

        sc.close();



    }
}
