package college.staff;

import college.civil.staff.Teacher;

public class Test {
	
	public static void main(String[] args) {
		
		Teacher civilTeacher=new Teacher(1,"Priya");
		civilTeacher.teachCivil();
		
		college.cse.staff.Teacher csTeacher=new college.cse.staff.Teacher(101, "Ronald");
		csTeacher.teachCSE();
		
		
	}

}
