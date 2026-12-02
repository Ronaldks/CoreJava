package encapsulationpack;

public class Employee {

	private String empName;
	private int empID;
	private int age;
	private double salary;
	private int experience;

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public int getEmpID() {
		return empID;
	}

	public void setEmpID(int empID) {
		this.empID = empID;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		if(age>18) {
			System.out.println("Eligible to Work");
			this.age = age;
		}
		else {
			System.out.println("not eligible to Work");
			System.exit(0);
		}
	}

	public double getSalary() {
		return salary;
	}

//	public void setSalary(double salary) {
//		this.salary = salary;
//	}

	public int getExperience() {
		return experience;
	}

	public void setExperience(int experience) {
		this.experience = experience;
		if(experience>=5) {
			salary=100000;
		}
		
		else if(experience>=3) {
			salary=50000;
		}
		
		else {
			salary=15000;
		}
	}

}
