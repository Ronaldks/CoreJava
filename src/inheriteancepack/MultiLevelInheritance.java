package inheriteancepack;

class vehicle{
	String brand;
	
	vehicle(String brand){
		this.brand=brand;
	}
	
	void start() {
		System.out.println(brand+" vehicle is starting.");
	}
}

class Carr extends vehicle{
	String fuelType;
	public Carr(String brand, String fuelType) {
		super(brand);
		this.fuelType = fuelType;
	}
	
	void drive() {
		System.out.println(brand+" runs on "+fuelType+ " .");
	}
}

class  ElectricCar extends Carr{
	int batteryCapacity;
	
	ElectricCar(String brand,int batteryCapacity){
		super(brand,"Electric");
		this.batteryCapacity=batteryCapacity;
	}
	
	void charge() {
		System.out.println(brand+ " electric car charging with "+ batteryCapacity+ " kwh battery");
	}
}



public class MultiLevelInheritance {

	public static void main(String[] args) {
		
		ElectricCar tesla=new ElectricCar("tesla", 75);
		tesla.start();
		tesla.drive();
		tesla.charge();
		
		
	}

}
