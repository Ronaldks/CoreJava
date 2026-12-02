package polymorphismPack;

class Staff{
	String name;
	int id;
	String department;
	double salary;
	
	
	Staff(){
		System.out.println("Default Constructor");
		System.out.println("==============");
	}
	
	Staff(String name){
		this.name=name;
	}
	Staff(String name,int id){
		this.name=name;
		this.id=id;
	}
	Staff(String name,int id,String department){
		this.name=name;
		this.id=id;
		this.department=department;
	}
	
	void showDetails() {
		System.out.println("Name:"+name);
		System.out.println("Staff Id: "+id);
		System.out.println("Department: "+department);
		System.out.println("Salary: "+salary);
		
	}
}

public class ConstructorOverloading {

	public static void main(String[] args) {
		
		Staff s0=new Staff();
		s0.showDetails();
		
		Staff s1=new Staff("Ronald");
		s1.showDetails();
		System.out.println("=================");
		Staff s2=new Staff("Ronald",12);
		s2.showDetails();
		System.out.println("=================");
		Staff s3=new Staff("Ronald",12,"Java spring");
		s3.showDetails();

		
	}

}
