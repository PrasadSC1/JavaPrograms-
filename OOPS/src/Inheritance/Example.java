package Inheritance;

class ElectronicDevice {
	String name;

	void powerOn(String name) {
		System.out.println("Name is:" + name);
	}
}

class SmartPhone extends ElectronicDevice {
	int id;

	void makeCall(String name, int id) {

		super.powerOn(name);
		System.out.println("Name is:" + name + " id is:" + id);
	}
}

class AndroidPhone extends SmartPhone {
	String dept;

	void runAndroidApp(String name, int id, String dept) {
		super.makeCall(name, id);
		System.out.println("Name is:" + name + " id is:" + id + " dept is:" + dept);
	}
}

public class Example {
	public static void main(String[] args) {
		AndroidPhone ob = new AndroidPhone();
		ob.runAndroidApp("Prasad", 101, "IT");
	}
}
