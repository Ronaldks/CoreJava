package associationpack;

class Organ{
	String organName;
	
	public Organ(String organName) {
		this.organName=organName;
	}
	
//	void printOragn() {
//		System.out.println("He have a: "+organName);
//	}
}

class Patient{
	String name;
	Organ organ;
	
	public Patient(String name,String organName) {
		this.name=name;
		this.organ=new Organ(organName);
		
	}
	
	void printDetails() {
		System.out.println(name+" has a "+organ.organName);
	}
}



public class LeariningComposition {

	public static void main(String[] args) {
		
		Patient ronald=new Patient("Ronald", "Brain");
		ronald.printDetails();


	}

}
