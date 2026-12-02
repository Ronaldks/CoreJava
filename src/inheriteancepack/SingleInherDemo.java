package inheriteancepack;

class Car{

	String make;
	int modelYear;
	double price;
	
	public Car(String make, int modelYear, double price) {
		super();
		this.make = make;
		this.modelYear = modelYear;
		this.price = price;
	}
}

class MyCar extends Car{
	String model;
	
	
	public MyCar(String model,String make,int modelYear, double price) {
		super(make,modelYear,price);
		this.model = model;
	}
	
	void CarDetails() {
		System.out.println("My car Details");
		System.out.println("Model: "+model);
		System.out.println("make: "+make);
		System.out.println("Price: "+price);
		System.out.println("Model year: "+modelYear);
	}


}

public class SingleInherDemo {

	public static void main(String[] args) {
		
		MyCar car1=new MyCar("victoris","maruthi",2026,12000);
		car1.CarDetails();

	}

}
