package basicJava;

import java.util.*;

public class Examp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		BankOperation b = new BankOperation();
		System.out.println("..BANK MANAGMENT SYSTEM ...");
		System.out.println("........!!!!!!!.........");

		while (true) {

			System.out.println("1  :  ADD User ");
			System.out.println("2  :  Deposite Amount ");
			System.out.println("3  :  Widrow Amount ");
			System.out.println("4  :  Print Passbook ");
			System.out.println("5  :  EXIT ");

			System.out.println();

			System.out.println("Please Enter Operation ");
			Scanner sc = new Scanner(System.in);
			int n = sc.nextInt();
			sc.nextLine(); // Consume the newline character

			switch (n) {
			case 1:
				b.addUser();
			case 2:
				b.deposit();
			case 3:
				b.withdraw();
			case 4:
				b.passBook();
			case 5:
				System.exit(0);
				break;
			default:
				System.err.println("Invalid Input");
			}
		}
	}
}

class Customer {

	public int id;
	public String name;
	public int bal;
	public long acountno;
	public String adr;
	public String mob;
	public String password;
	public ArrayList<Transaction> t = new ArrayList<>();

	public Customer(int id, String name, int bal, long acountno, String adr, String mob, String password,
			ArrayList<Transaction> t) {

		this.id = id;
		this.name = name;
		this.bal = bal;
		this.acountno = acountno;
		this.adr = adr;
		this.mob = mob;
		this.password = password;
		this.t = t;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getBal() {
		return bal;
	}

	public void setBal(int bal) {
		this.bal = bal;
	}

	public long getAcountno() {
		return acountno;
	}

	public void setAcountno(long acountno) {
		this.acountno = acountno;
	}

	public String getAdr() {
		return adr;
	}

	public void setAdr(String adr) {
		this.adr = adr;
	}

	public String getMob() {
		return mob;
	}

	public void setMob(String mob) {
		this.mob = mob;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public ArrayList<Transaction> getT() {
		return t;
	}

	public void setT(ArrayList<Transaction> t) {
		this.t = t;
	}

	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + ", bal=" + bal + ", acountno=" + acountno + ", adr=" + adr
				+ ", mob=" + mob + ", password=" + password + ", t=" + t + "]";
	}
}
class BankOperation {
	List<Customer> list = new ArrayList<Customer>();
	Scanner sc = new Scanner(System.in);

	void addUser() {
		System.out.println("Enter User Name");
		String n = sc.next();

		System.out.println("Enter user mob");
		String m = sc.next();

		System.out.println("Enter user address");
		String addr = sc.next();

		System.out.println("Enter user Password");
		String pass = sc.next();

		System.out.println("Enter user accountno");
		long ac = sc.nextLong();

		int i = list.size() + 1;
		int bal = 0;

		ArrayList<Transaction> pa = new ArrayList<Transaction>();
		pa.clear();

		Customer c = new Customer(i, n, bal, ac, addr, m, pass, pa);

		list.add(c);
		System.out.println(list);
	}

	void deposit() {
		System.out.println("Enter Accoount No");
		long a = sc.nextLong();

		System.out.println("Enter Ammount to deposite");
		long amt = sc.nextLong();

		System.out.println("Enter Password to verify");
		String s = sc.next();

		int f = 0;
		for (int i = 0; i < list.size(); i++) {
			Customer o = (Customer) list.get(i);

			if (o.acountno == a && o.password.equals(s)) {
				f = 1;
			}
		}
		if (f == 1) {
			for (int i = 0; i < list.size(); i++) {
				Customer o = (Customer) list.get(i);

				if (o.acountno == a) {
					o.bal = (int) (o.bal + amt);

					Transaction tr = new Transaction((int) amt, "Deposite");
					o.t.add(tr);
				}
			}
		} else {
			System.out.println("Wrong Account no");
		}
		System.out.println(list);
	}

	void withdraw() {
		System.out.println("Enter Accoount No");
		long a = sc.nextLong();

		System.out.println("Enter Ammount to Withdrawl");
		long amt = sc.nextLong();

		System.out.println("Enter Password to verify");
		String s = sc.next();

		int f = 0;
		for (int i = 0; i < list.size(); i++) {
			Customer o = (Customer) list.get(i);

			if (o.acountno == a && o.password.equals(s)) {
				f = 1;
			}
		}
		if (f == 1) {
			for (int i = 0; i < list.size(); i++) {
				Customer o = (Customer) list.get(i);

				if (o.acountno == a) {
					o.bal = (int) (o.bal - amt);

					System.out.println("Amount Rremain :" + o.bal);

					Transaction tr = new Transaction((int) amt, "Widrowal");
					o.t.add(tr);
				}
			}
		} else {
			System.out.println("Insuficient Balance or Wrong Acount NO");
		}
		System.out.println(list);
	}

	void passBook() {

		System.out.println("Enter The Account no....");
		long a = sc.nextLong();
		int f = 0;

		for (int i = 0; i < list.size(); i++) {
			Customer o = (Customer) list.get(i);

			if (o.acountno == a) {
				f = 1;
			}
		}
		if (f == 1) {
			for (int i = 0; i < list.size(); i++) {
				Customer o = (Customer) list.get(i);
				if (o.acountno == a) {
					for (Transaction tt : o.t) {
						System.out.println(tt.toString());
					}
				}
			}
		} else {
			System.out.println("Wrong Account No...");
		}
		System.out.println();
	}
}

class Transaction {

	int amount;
	String operation;

	public Transaction(int amount, String operation) {
		super();
		this.amount = amount;
		this.operation = operation;
	}

	@Override
	public String toString() {
		return "Transaction [amount=" + amount + ", operation=" + operation + "]";
	}
}