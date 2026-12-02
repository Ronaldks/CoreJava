package staticpack;

class MCAStudent{
	int rollNo;
	String name;
	static String courseName="MCA";
	
	MCAStudent(int r,String n){
		name=n;
		rollNo=r;
	}
	
	void displayDetails() {
		System.out.println(rollNo);
		System.out.println(name);
		System.out.println(courseName);
	}
}


public class StaticCommonObject {

	public static void main(String[] args) {
		
		MCAStudent stu1=new MCAStudent(100,"ronald");
		stu1.displayDetails();
		
		MCAStudent stu2=new MCAStudent(101,"jithu");
		stu2.displayDetails();


		
				
		
		

	}

}
