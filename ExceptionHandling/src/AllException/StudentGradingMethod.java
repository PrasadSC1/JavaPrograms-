/*
 * create a class invalidGradeException,emptygradelistexception,
 * invalidGradingoPERATIONEXCEPTION which are extending the Exception class .
Create a student grading System class managing student grades 
create a studentgradingSystem class and perform the following-
1.take two instance variables total grades and totalSum and initialize
 them using the zero paramererized constructor Create a method and addGrade 
 which accepts a parameter grade and performs the operation to calculate total 
 sum and total grade
create another method to calculate the average of the grades  an dwill return 
the average

note- the addGrade method throw an exception invalid grade exception also the 
grades must be in between 0 to 100
the calculate average method if is equal to zero throw an exception empty gradelist
exception
create a method remove grade which accepts a parameter index and throw an exception 
invalid gradingoperationexception.

create a main class with a main method ,create a object of student grading system 
class the main method is going to handel all the exception using try catch
 */
package AllException;

import java.util.Scanner;

class InvalidGradingException extends Exception {

}

class EmptyGradeListException extends Exception {

}

class StudentGrading {
	int totalGrade;
	int totalSum;

	public void addGrade(int[] a, int length) throws InvalidGradingException {
		for (int i = 0; i < a.length; i++) {
			if (a[i] < 0 || a[i] > 100) {
				throw new InvalidGradingException();
			} else {
				totalSum = totalSum + a[i];
			}
		}
		totalGrade = totalSum / length;
	}

	int averageOfGrade() throws EmptyGradeListException {

		if (totalGrade == 0) {
			throw new EmptyGradeListException();
		}
		return totalGrade;
	}
}

public class StudentGradingMethod {

	public static void main(String[] args) throws Exception {

		int length = 5;
		Scanner s = new Scanner(System.in);
		int[] marks = new int[length];
		System.out.print("Enter Marks : ");
		for (int i = 0; i < marks.length; i++) {
			marks[i] = s.nextInt();
		}
		StudentGrading stud = new StudentGrading();

		try {
			stud.addGrade(marks, length);

			double avg = stud.averageOfGrade();
			System.out.println(avg);
		} catch (InvalidGradingException | EmptyGradeListException e) {
			System.out.println("Exception catch..");
		}
	}
}