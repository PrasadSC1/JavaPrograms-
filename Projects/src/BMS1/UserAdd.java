package BMS1;

import java.util.*;

public class UserAdd extends Bank {

	public static void main(String[] args) {

		while (true) {
			System.out.println("Press 1 : Register User");
			System.out.println("Press 2 : Deposit Amount");
			System.out.println("Press 3 : Withdraw Amount");
			System.out.println("Press 4 : View Passbook");
			System.out.println("Press 5 : Exit");

			Scanner sc = new Scanner(System.in);
			System.out.print("Your Choice:");
			int n = sc.nextInt();
			sc.nextLine();

			switch (n) {
			case 1:
				int length = Bank.list.size();
				int accountNumber = length + 1;

				System.out.print("Enter name: ");
				String name = sc.nextLine();
				System.out.print("Set Password: ");
				String pass = sc.nextLine();
				Bank.addUser(accountNumber, name, pass);
				break;
			case 2:
				System.out.print("Enter Account Number: ");
				int accountNoDeposit = sc.nextInt();
				System.out.print("Enter Deposit Amount: ");
				double depositAmount = sc.nextDouble();
				System.out.print("Enter Your password: ");
				String password = sc.next();
				Bank.deposit(accountNoDeposit, depositAmount, password);
				break;
			case 3:
				System.out.print("Enter Account Number: ");
				int accountNoWithdraw = sc.nextInt();
				System.out.print("Enter Withdraw Amount: ");
				double withdrawAmount = sc.nextDouble();
				System.out.print("Enter Password: ");
				String withdrawPassword = sc.next();
				Bank.withdraw(accountNoWithdraw, withdrawAmount, withdrawPassword);
				break;
			case 4:
				System.out.print("Enter Account Number: ");
				int accountNoPassbook = sc.nextInt();
				Bank.passBook(accountNoPassbook);
				break;
			case 5:
				System.exit(0);
				break;
			default:
				System.err.println("Invalid Input");
			}
		}
	}
}