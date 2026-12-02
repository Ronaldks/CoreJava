package abstractpack;

abstract class DemoVehicle {
	abstract void start();

	abstract void stop();
}

abstract class DemoCar extends DemoVehicle {
	void stop() {
		System.out.println("The car stops with brakes");
	}
	// start() is still abstract so car remain abstract ie democar is an abstract
	// class which is inheriting demo vehicle so we dont need to give methods
	// definitions
}

class DemoMaruti extends DemoCar {
	void start() {
		System.out.println("Maruti Starts with a key");
	}
}

public class DemoAbstract {

	public static void main(String[] args) {

		DemoMaruti maruti = new DemoMaruti();
		maruti.start();
		maruti.stop();

	}

}
