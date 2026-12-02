package inheriteancepack;

class MyDetails{

	String name;
	int age;
	int rollNo;
	
	
	public MyDetails(String name, int age, int rollNo) {
		this.name = name;
		this.age = age;
		this.rollNo = rollNo;
	}
}

class CourseDetails extends MyDetails{

	String CourseName;
	int CourseDuration;
	double cgpa;
	public CourseDetails(String name, int age, int rollNo, String courseName, int courseDuration,double cgpa) {
		super(name, age, rollNo);
		this.CourseName = courseName;
		this.CourseDuration = courseDuration;
		this.cgpa=cgpa;
	}
	
	void PrintStudentDetails() {
		System.out.println("Student name: "+name);
		System.out.println("Age: "+age);
		System.out.println("ROll Number: "+rollNo);
		System.out.println("Course Name: "+CourseName);
		System.out.println("Course Duration: "+CourseDuration+" months");
		System.out.println("CGPA: "+cgpa);
	}
}



public class SingleInher {

	public static void main(String[] args) {
		
		CourseDetails stu1= new CourseDetails("Ronald",22,100,"java spring",5,7.5);
		stu1.PrintStudentDetails();

	}

}
