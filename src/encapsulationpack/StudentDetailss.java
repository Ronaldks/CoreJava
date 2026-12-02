package encapsulationpack;

public class StudentDetailss {
	
	public static void main(String[] args) {
		
		
		Studentt obj=new Studentt("Ronald K S", 100, 22);
		
//		obj.setName("Ronald");
//		obj.setRollNo(100);
//		obj.setAge(22);
		
		System.out.println("Name: "+obj.getName());
		System.out.println("Roll number: "+obj.getRollNo());
		System.out.println("Age: "+obj.getAge());
	}

}
