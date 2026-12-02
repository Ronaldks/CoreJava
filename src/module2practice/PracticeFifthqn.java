package module2practice;

abstract class Vehicle {
	String vehicleName;
	int days;
	int totalCost = 1;

	public Vehicle(String vehicleName, int days) {
		this.vehicleName = vehicleName;
		this.days = days;
	}

	public abstract int calculateRentalCost();
}

class Car extends Vehicle {
//	int days;

	Car(String vehicleName, int days) {
		super(vehicleName, days);
		// this.days=days;
	}

	@Override
	public int calculateRentalCost() {

		return totalCost = days * 50;

		// System.out.println("Car rental for " + days + " days: $" + totalCost);
	}

}

class Bike extends Vehicle {

	public Bike(String vehicleName, int days) {
		super(vehicleName, days);
		// this.days=days;

	}

	@Override
	public int calculateRentalCost() {
		return totalCost = days * 20;
		// System.out.println("Bike rental for " + days + " days: $" + totalCost);

	}

}

class Truck extends Vehicle {

	public Truck(String vehicleName, int days) {
		super(vehicleName, days);
		// this.days=days;

	}

	@Override
	public int calculateRentalCost() {
		return totalCost = days * 100;
		// System.out.println("Truck rental for " + days + " days: $" + totalCost);

	}

}

public class PracticeFifthqn {

	public static void main(String[] args) {

		// Car baleno=new Car("Baleno", 2);
		// Bike shine=new Bike("shine", 5);
		// Truck truck1=new Truck("Truck1", 10);

		Vehicle[] vehicles = { new Car("baleno", 5), new Bike("shine", 2), new Truck("truck1", 3) };

		int total = 0;

		for (Vehicle v : vehicles) {

			int cost = v.calculateRentalCost();

			System.out.println(v.vehicleName + " rented for " + v.days + " : $" + cost);
			total += cost;

		}
		System.out.println("The total cost is: $"+total);
	}

}
