package oopspack;
import java.util.Scanner;

class Employee{

	int empId;
	 String empName;
	int empSalary;
	
	public Employee(int empId, String empName, int empSalary) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empSalary = empSalary;
	}
	
	void display() {
		System.out.println("Employee Name: "+empName);
		System.out.println("Employee ID: "+empId);
		System.out.println("Employee Salary: "+empSalary);
	}
}



public class ClassAndConstructorAndMethods {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Employee Name: ");
		String empName=sc.next();
		
		System.out.println("Enter Employee ID: ");
		int empId=sc.nextInt();
		
		System.out.println("Enter employee Salary: ");
		int empSalary=sc.nextInt();
		
		Employee empOne=new Employee(empId,empName,empSalary);
		empOne.display();
		
		sc.close();

	}

}
