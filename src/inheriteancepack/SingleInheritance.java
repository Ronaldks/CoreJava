package inheriteancepack;

//=====parent class=====
class Teacher {
	public String name;
	public int age;

	Teacher(String name, int age) {
		this.name = name;
		this.age = age;

	}

	void teach() {
		System.out.println(name + " is teacheing");
	}
}

//=====child class======
class MathsTeacher extends Teacher {
	String subject;

	MathsTeacher(String name, int age, String subject) {
		super(name, age);
		this.subject = subject;
	}

	void explainMathConcept() {
		System.out.println(name + " is explaining " + subject + " is " + age + " years old..");
	}
}

public class SingleInheritance {

	public static void main(String[] args) {
		
		MathsTeacher teach1=new MathsTeacher ("Ronald",22,"calculus");
		teach1.teach();//from parent class
		teach1.explainMathConcept();
		

	}

}
