package oopspack;

class Employ{
	
	
	void showDetails(String name,String role) {
		System.out.println("Name: "+name);
		System.out.println("Role: "+role);
	}
}


class Manager extends Employ{
	void showDetails(String name,String role) {
		System.out.println("Name: "+name);
		System.out.println("Role: "+role);
	}
	
	void show() {
		super.showDetails("Arun","Developer");   //parent class method calling using super
		showDetails("Akhil","Accountant");   //child class method 
		this.showDetails("Ronald", "Manager");   //this can also be used
	}
	
}

public class SuperClassSubClassSameMethod {

	public static void main(String[] args) {
		
		Manager m1=new Manager();
		m1.show();
				
		
		

	}

}
