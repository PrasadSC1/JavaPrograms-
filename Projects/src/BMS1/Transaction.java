package BMS1;
class Transaction {
	String operation;
	double amount;

	public Transaction(String operation, double amount) {
		super();
		this.operation = operation;
		this.amount = amount;
	}

	@Override
	public String toString() {
		return "Transaction [operation=" + operation + ", amount=" + amount + "]";
	}
}