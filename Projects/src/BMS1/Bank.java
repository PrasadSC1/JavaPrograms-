package BMS1;

import java.util.*;

class Bank {
	static List<Customer> list = new ArrayList<Customer>();

	Transaction trans = new Transaction(null, 0);

	static void addUser(int accountNo, String name, String pass) {
		Customer c1 = new Customer(accountNo, name, 0, 0.0, pass);
		System.out.println("Your Account Number is : " + c1.accountNo);
		list.add(c1);
	}

	static void deposit(int accountNo, double amount, String Pass) {
		int cnt = 0;
		for (Customer a : list) {
			if (accountNo == a.accountNo && a.password.equals(Pass)) {
				a.balance = a.balance + amount;
				System.out.println("Current balance is : " + a.balance);

				Transaction trans = new Transaction("deposit", amount);
				a.transactions.add(trans);
			} else {
				cnt++;
			}
		}
		if (cnt == list.size()) {
			System.out.println("Invalid Password or Account Number");
		}

		Customer cons = new Customer(accountNo, null, accountNo, null, Pass);
		list.add(cons);
	}

	static void withdraw(int accountNo, double amount, String password) {
		int cnt = 0;
		for (Customer a : list) {
			if (accountNo == a.accountNo && a.balance >= amount && a.password.equals(password)) {
				a.balance = a.balance - amount;
				System.out.println("Current balance is:" + a.balance);

				Transaction trans = new Transaction("withdraw", amount);
				a.transactions.add(trans);
			} else {
				cnt++;
			}
		}
		if (cnt == list.size()) {
			System.out.println("Invalid Password or Account Number");
		}
	}

	static void passBook(int accountNo) {
		int cnt = 0;

		for (Customer a : list) {

			if (accountNo == a.accountNo) {
				System.out.println("Balance: " + a.balance);
				System.out.println("Transactions: " + a.transactions);
//				for (Transaction transaction : a.transactions) {
//					System.out.println(transaction);
//				}
			} else
				cnt++;
		}
		if (cnt == list.size())
			System.out.println("Invalid Password or Account Number");
	}
}