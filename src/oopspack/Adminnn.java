package oopspack;

class Adminn{
	int empRoll;
	String empName;
	
	public Adminn() {
		
	}
	
	public Adminn(Adminn admin) {
		empRoll=admin.empRoll;
		empName=admin.empName;
	}
	
	public void printDetails() {
		System.out.println(empRoll+" "+empName);
	}
	
}

public class Adminnn {

	public static void main(String[] args) {
		
		Adminn objOne=new Adminn();
		objOne.printDetails();
		
		Adminn objTwo=new Adminn();
		objTwo.printDetails();

	}

}
