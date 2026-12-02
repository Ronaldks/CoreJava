package polymorphismPack;


class Father{
	void printDetails() {
		System.out.println("Father name is Aravind..");
	}
	void fatherdetails() {
		System.out.println("Father is Businessman");
	}
}

class Daughter extends Father{
	@Override
	void printDetails() {
		
		System.out.println("Daughter name is Anjali");
		super.printDetails();
	}
	void daughterdetails() {
		System.out.println("Daughter is a doctor");
	}
}

public class UpcastingDemo {

	public static void main(String[] args) {
		
		Father daughter =new Daughter();  //UPcasting  referring to the parent class variable
		daughter.printDetails();
		
		daughter.fatherdetails();
		
		//daughter.daughterdetails()   we cant access this because the object refiers to parent class.
		
		
		

	}

}
