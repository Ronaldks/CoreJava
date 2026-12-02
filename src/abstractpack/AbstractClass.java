package abstractpack;

abstract class SMS {

	String msg;

	public SMS(String msg) {
		this.msg = msg;
	}

	abstract void addStudent();

	abstract void removeStudent();

	void display() {
		System.out.println("Student Management System");
	}

}

class Student extends SMS {

	String name;

	public Student(String name, String msg) {
		super(msg);
		this.name = name;

	}

	@Override
	void addStudent() {
		System.out.println(name+" " + msg+ " Sucessfully!!!");
	}

	@Override
	void removeStudent() {
		System.out.println(name+" " + msg + " Sucessfully!!! ");
	}

}

public class AbstractClass {

	public static void main(String[] args) {

		// SMS obj1=new SMS(); Cannot instantiate the type SMS
		
		Student stuOne=new Student("Campbel","added to the the group");
		stuOne.addStudent();
		
		Student stuTwo=new Student("Ronald","Removed from the group");
		stuTwo.removeStudent();

	}

}
