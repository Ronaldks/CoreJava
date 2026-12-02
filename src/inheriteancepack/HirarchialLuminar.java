package inheriteancepack;

class Luminar {

	String compName = "Luminar";
	String email = "luminar@gmail.com";
	String location;

	public Luminar(String location) {
		this.location = location;
	}

	void printCompanyDetails() {
		System.out.println("Company Name: " + compName);
		System.out.println("Emal:" + email);
		System.out.println("location: " + location);
	}
}

class Java extends Luminar {

	String courseName = "Java";
	double courseFee;
	int courseDuration;

	public Java(String location, double courseFee, int courseDuration) {
		super(location);
		this.courseFee = courseFee;
		this.courseDuration = courseDuration;
	}

	void printJavaDetails() {
		System.out.println("Course Name: " + courseName);
		System.out.println("Course Fees: " + courseFee);
		System.out.println("Course Duration: " + courseDuration + " Months");
	}
}

class Python extends Luminar {
	String courseName = "Python";
	double courseFee;
	int courseDuration;

	public Python(String location, double courseFee, int courseDuration) {
		super(location);
		this.courseFee = courseFee;
		this.courseDuration = courseDuration;
	}

	void printPythonDetails() {
		System.out.println("Course Name: " + courseName);
		System.out.println("Course Fees: " + courseFee);
		System.out.println("Course Duration: " + courseDuration);
	}

}

public class HirarchialLuminar {

	public static void main(String[] args) {

		Java java1 = new Java("kochi", 55000, 5);
		java1.printCompanyDetails();
		java1.printJavaDetails();

		System.out.println("=============================================");

		Python python1 = new Python("Calicut", 70000, 10);
		python1.printCompanyDetails();
		python1.printPythonDetails();

	}

}
