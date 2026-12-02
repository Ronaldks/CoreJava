package associationpack;

class Studentt{
	String name;
	
	Studentt(String name){
		this.name=name;
	}
}

class Department{
	String deptName;
	Studentt student;
	
	Department(String deptName,Studentt student){
		this.deptName=deptName;
		this.student=student;
	}
}

public class AggregationExample {

	public static void main(String[] args) {
		
		Studentt s=new Studentt("Ronald");
		System.out.println("Student name: "+s.name);
		
		Department d=new Department("CS",s);
		
		System.out.println(d.deptName+ " has student "+ d.student.name);

	}

}
