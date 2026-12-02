package inheriteancepack;

class Company{
	String compName;
	
	public Company(String compName) {
		this.compName=compName;
	}
	
	void printComapny() {
		System.out.println("Company Name: "+compName);
	}
}


class Department extends Company{
	String deptName;
	int deptID;
	
	public Department(String compName,String deptName,int deptID) {
		super(compName);
		this.deptName=deptName;
		this.deptID=deptID;
	}
	
	void printDepartment() {
		System.out.println("Department Name: "+deptName);
		System.out.println("Departmnet ID: "+deptID);
	}
}


class Manager extends Department{
	String managerName;
	
	public Manager(String compName, String deptName, int deptId, String managerName) {
		super(compName, deptName, deptId);
		this.managerName = managerName;
	}
	
	void printManager() {
		System.out.println("manager Name: "+managerName);
	}
}


class Employee extends Manager{
	String empName;
	int age;
	long phone;
	
	public Employee(String compName, String deptName, int deptId, String managerName, String empName, int age, long phone) {
		super(compName, deptName, deptId, managerName);
		this.empName = empName;
		this.age = age;
		this.phone = phone;
	}
	
	void printEmployee() {
		System.out.println("Employee name: "+empName);
		System.out.println("Age: "+age);
		System.out.println("phone: "+phone);
	}
}


public class Corporate {

	public static void main(String[] args) {
		
		Employee empOne=new Employee("EY","Devops",101,"Jithu","Ronald",22,9656690118L);
		
		empOne.printComapny();
		empOne.printDepartment();
		empOne.printManager();
		empOne.printEmployee();
		
	}

}
