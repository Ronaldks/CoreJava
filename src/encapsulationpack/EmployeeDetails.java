package encapsulationpack;

public class EmployeeDetails {

	public static void main(String[] args) {

		System.out.println("=====Enter Employee Details: =====");

		Employee empOne = new Employee();

		System.out.println();

		empOne.setEmpName("Ronald K S");
		System.out.println(empOne.getEmpName());
		empOne.setAge(22);
		empOne.setEmpID(101);
		empOne.setExperience(6);


		System.out.println(empOne.getAge());
		System.out.println(empOne.getEmpID());
		System.out.println(empOne.getExperience());
		System.out.println(empOne.getSalary());

	}

}
