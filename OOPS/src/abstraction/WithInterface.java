package abstraction;

interface MessageService {
	void sendMessage(String message, String receiptent);

	void receiveMessage(String message, String sender);
}

class EmailService implements MessageService {
	@Override
	public void sendMessage(String message, String receiptent) {
		System.out.println(receiptent + " : " + message);
	}

	@Override
	public void receiveMessage(String message, String sender) {
		System.out.println(sender + " : " + message);
	}
}

class SmsService implements MessageService {
	@Override
	public void sendMessage(String message, String receiptent) {
		System.out.println(message + " : " + receiptent);
	}

	@Override
	public void receiveMessage(String message, String sender) {
		System.out.println(message + " : " + sender);
	}
}

public class WithInterface {
	public static void main(String[] args) {
		EmailService email = new EmailService();
		email.sendMessage("Please join meeting...", "Omkar");
		email.receiveMessage("Joining in few Minutes...", "Prasad");

		SmsService sms = new SmsService();
		sms.sendMessage("Call Pick Kar....", "Aditya");
		sms.receiveMessage("Nahi Uchalat jaaa...", "Omkar");
	}
}