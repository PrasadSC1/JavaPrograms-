package basicJava;
import java.util.Scanner;

public class Average {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
		System.out.print("Enter marks of Maths : ");
		int maths = sc.nextInt();

		System.out.print("Enter marks of Bio : ");
		int bio = sc.nextInt();

		System.out.print("Enter marks of Chem : ");
		int chem = sc.nextInt();

		System.out.print("Enter marks of Phy : ");
		int phy = sc.nextInt();

		System.out.print("Enter marks of Marathi : ");
		int marathi = sc.nextInt();

        int total = marathi + bio + maths + phy + chem;
         System.out.print("Total Marks = ");
        System.out.println(total);

        double perantage = (total * 100 )/500;
         System.out.print("Agerage of 5 Subjects = ");
        System.out.println(perantage);

        if (perantage>90) {
            System.out.println("First Class");
        }

        else if (perantage>70) {
            System.out.println("Second Class");
        }

        else if (perantage>50) {
            System.out.println("Third Class");
        }

        else if (perantage>35) {
            System.out.println("Pass");
        }

        else {
            System.out.println("Fail");
        }
        sc.close();
    }
}
