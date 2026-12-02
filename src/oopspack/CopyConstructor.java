package oopspack;


class Admin{
	int empRoll;
	String empName;
	
	public Admin(int roll,String name) {
		empRoll=roll;
		empName=name;
	}
	
	public Admin(Admin admin) {
		empRoll=admin.empRoll;
		empName=admin.empName;
	}
	public void printDetails() {
		System.out.println(empRoll+" "+empName);
	}

}



public class CopyConstructor {

	public static void main(String[] args) {
		
		Admin objOne=new Admin(23,"Ronald");
		objOne.printDetails();
		
		Admin objTwo=new Admin(objOne);
		objTwo.printDetails();
		

	}

}
