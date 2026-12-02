package abstractpack;

abstract class Employee {
	String name;
	int age;
	String department;
	int salary;
	String role;

	public Employee(String name, int age, String department, int salary, String role) {
		this.name = name;
		this.age = age;
		this.department = department;
		this.salary = salary;
		this.role = role;
	}

	abstract void displayDetails();

	abstract void printSalary();

	void printBanner() {
		System.out.println("=====Employee Details=====");
	}
}

class Developer extends Employee {

	String domainLanguage;

	public Developer(String name, int age, String department, int salary, String domainLanguage, String role) {
		super(name, age, department, salary, role);
		this.domainLanguage = domainLanguage;
	}

	@Override
	void displayDetails() {
		System.out.println("Employee Name:  " + name);
		System.out.println("Age: " + age);
		System.out.println("Department: " + department);
		System.out.println("Domain Language: " + domainLanguage);
		System.out.println("Role: " + role);

	}

	@Override
	void printSalary() {
		System.out.println("Salary: " + salary);
		System.out.println("Salary after Bonus: "+(salary+(salary*(50.0/100.0))));

	}

}


class Manager extends Employee{
	int teamsize;

	public Manager(String name, int age, String department, int salary, String role,int teamsize) {
		super(name, age, department, salary, role);
		this.teamsize=teamsize;
	}

	@Override
	void displayDetails() {
		System.out.println("Employee Name:  " + name);
		System.out.println("Age: " + age);
		System.out.println("Department: " + department);
		System.out.println("Role: "+role);
		System.out.println("Team size: "+teamsize);

		
	}

	@Override
	void printSalary() {
		System.out.println("Salary: " + salary);
		System.out.println("Salary after Bonus: "+(salary+(salary*(50.0/100.0))));
		
	}
	
}

public class EmployeeManagement {

	public static void main(String[] args) {
		
		
		
		Developer devOne=new Developer("Ronald",22,"Application Development",40000,"Java","Software Architect");
		devOne.printBanner();
		System.out.println();
		devOne.displayDetails();
		devOne.printSalary();
		
		System.out.println("=============================================================");
		
		Manager manOne=new Manager("Italian Campbel",22,"Operations",50000,"Oeprations and Development Manager",20);
		manOne.displayDetails();
		manOne.printSalary();
		
	}

}
