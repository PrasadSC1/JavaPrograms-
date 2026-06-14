package abstraction;

interface Vehicle {
	void start();

	default void stop() {
		System.out.println("vehicle stopped");
	}

	static void horn() {
		System.out.println("Jaldi waha hato");
	}

	private void maintance() {
		System.out.println("Last maintance on 31 jan");
	}

	default void service() {
		System.out.println("Service done");
		maintance();
	}
}

class Car implements Vehicle {
	@Override
	public void start() {
		System.out.println("vehicle started");
	}
}

public class RoutineExampleInterface {

	public static void main(String[] args) {
		Car a = new Car();
		a.start();
		Vehicle.horn();
		a.service();
		a.stop();
	}
}