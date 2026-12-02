package polymorphismPack;

class Institute{
	
	void printInstitute(String name,String place) {
		System.out.println("Institute name: "+name);
	}
	
	void printInstitute(long phone) {
		System.out.println("Contact number: "+phone);
	}
	
	void printInstitute(String type) {
		System.out.println("Type of institute: "+type);
	}
}



public class MethodOverloadingExample {

	public static void main(String[] args) {
		
		Institute ins1=new Institute();
		ins1.printInstitute("Luminar","kochi");
		ins1.printInstitute(9656690118L);
		ins1.printInstitute("Software Institute");
	}

}
