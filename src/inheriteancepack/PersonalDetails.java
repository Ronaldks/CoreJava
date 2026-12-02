package inheriteancepack;

class MyDetailss {

	String name;
	String place;
	int age;
	long phone;
	String email;

	public MyDetailss(String name, String place, int age, long phone, String email) {
		this.name = name;
		this.place = place;
		this.age = age;
		this.phone = phone;
		this.email = email;
	}
}

class Graduation extends MyDetailss {

	int gradYear;
	String gradSubject;
	String college;

	public Graduation(String name, String place, int age, long phone, String email, int gradYear, String gradSubject,
			String college) {
		super(name, place, age, phone, email);
		this.gradYear = gradYear;
		this.gradSubject = gradSubject;
		this.college = college;
	}

	void printGraduation() {
		System.out.println("Student Name: " + name);
		System.out.println("Place: " + place);
		System.out.println("Age: " + age);
		System.out.println("Phone number: " + phone);
		System.out.println("Email: " + email);
		System.out.println("Graduating Year: " + gradYear);
		System.out.println("Major: " + gradSubject);
		System.out.println("College Name: " + college);
	}

}

public class PersonalDetails {

	public static void main(String[] args) {

		Graduation stu1 = new Graduation("Ronald", "Malappuram", 22, 9656690118L, "ksronald718@gmail.com", 2026,
				"Computer Science", "Jyothi Eng College");
		stu1.printGraduation();

	}

}
