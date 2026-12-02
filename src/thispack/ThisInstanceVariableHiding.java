package thispack;

class Student{
	int rollNo;
	String name;
	
	public Student(int rollNo,String name) {
		this.rollNo=rollNo; //we use this keyword to differetiate the instance variable and parameters in the constuctors if both got the same name
		this.name=name; //if we not use "this" keyword the default values will be passed to the varibles according to their datatypes like 0 for int and null for String
	}
	
	public void displayStudentDetails() {
		System.out.println(rollNo+ " "+ name);
	}
}


public class ThisInstanceVariableHiding {

	public static void main(String[] args) {
		
		Student stuOne=new Student(23,"Ronald");
		stuOne.displayStudentDetails();
		

	}

}
