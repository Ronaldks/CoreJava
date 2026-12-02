package associationpack;

class Teacher{
	String name;
	Teacher(String name){
		this.name=name;
	}
}

class Student{
	String name;
	Student(String name){
		this.name=name;
	}
}

public class AssociationExample {  //example for association

	public static void main(String[] args) {
		
		Teacher t=new Teacher("Arun");
		Student s=new Student("Ronald");
		
		System.out.println(t.name+" teaches "+s.name);

	}

}
