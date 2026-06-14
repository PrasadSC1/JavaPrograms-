package BMS1;

import java.util.*;
class Customer {
	int accountNo;
	String name;
	int mobileNo;
	Double balance;
	String password;
	List<Transaction> transactions = new ArrayList<Transaction>();

	public Customer(int accountNo, String name, int mobileNo, Double balance, String password) {
		super();
		this.accountNo = accountNo;
		this.password = password;
		this.name = name;
		this.mobileNo = mobileNo;
		this.balance = (balance != null) ? balance : 0.0;
	}

	@Override
	public String toString() {
		return "Customer [accountNo=" + accountNo + ", name=" + name + ", mobileNo=" + mobileNo + ", balance=" + balance
				+ ", password=" + password + ", transactions=" + transactions + "]";
	}
}