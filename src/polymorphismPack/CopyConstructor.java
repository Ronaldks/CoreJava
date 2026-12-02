package polymorphismPack;


class Staf{
	String name;
	int age;
	
	public Staf(String name, int age) {
		this.name = name;
		this.age = age;
	}
	
	Staf(Staf s){
		this.name=s.name;
		this.age=s.age;
	}
	
	
	void printDetails() {
		System.out.println("name: "+name);
		System.out.println("Age: "+age);
	}
}


public class CopyConstructor {

	public static void main(String[] args) {
		
		Staf s1=new Staf("Ronald",101);
		s1.printDetails();
		
		System.out.println("=========");
		//printing copy constructor details
		Staf s2=new Staf(s1);
		s2.printDetails();
	}

}
