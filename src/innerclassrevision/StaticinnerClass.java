package innerclassrevision;

class University{
	
	
	static class Student{
		String name;
		int rollNo;
		static String clgCode="JEC100";
		
		Student(String name,int rollNo){
			this.name=name;
			this.rollNo=rollNo;
		}
		
		void printStudent() {
			System.out.println("===Student Details===");
			System.out.println("Name: "+name);
			System.out.println("RollNo: "+rollNo);
		}
		
		static void showCollegeCode() {
			System.out.println("College Code: "+clgCode);
		}
		
	}
}

public class StaticinnerClass {

	public static void main(String[] args) {
		
		
		University.Student stu1=new University.Student("Ronald K S", 100);
		
		stu1.printStudent();
		University.Student.showCollegeCode();
		
	}

}
