package oopspack;

class Person{
	String name="Arun";
	int age=23;
}

class Student extends Person{
	
	String name="Devu";
	int age=21;
	
	void showNames() {
		System.out.println("Subclass variable: "+name);
		System.out.println("superclass variable: "+super.name);  //if we not use super.name it will call the childclass data 
		System.out.println("subclass variable: "+age);
		System.out.println("superclass Variable: "+super.age);   //if we not use super.name it will call the childclass data
	}
}




public class SuperSubVariables {

	public static void main(String[] args) {
		
		Student s1=new Student();
		s1.showNames();
		
		
	}

}
