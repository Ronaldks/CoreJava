package abstractpack;


abstract class Vehicle{
	
	static String manufacurer;
	
	String make;
	String brand;
	

	static {
		manufacurer="Tata Motors";
	}
	
	{
		make="5-Door Hatchback city Car";
	}
	
	public Vehicle(String brand) {
		this.brand = brand;
	}
	
	void showDetails() {
		System.out.println("Manufacturer: "+manufacurer);
		System.out.println("Make: "+make);
		System.out.println("Brand: "+brand);
	}
	
	abstract void run();	
}



class Car extends Vehicle{
	
	int speed;

	public Car(String brand,int speed) {
		super(brand);
		this.speed=speed;
		}

	@Override
	void run() {
		
		System.out.println("Speed: "+speed+" kmm/h");
	}
}

public class TestAbstract {

	public static void main(String[] args) {
		
		Car c=new Car("Tata Tiago",66);
		c.showDetails();
		c.run();
		
	}

}
