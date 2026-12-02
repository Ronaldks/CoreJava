package abstractpack;

interface Father {
	void printfather(String name, int age, long phoneno);
}

interface Mother {

	void printmother(String name, int age, long phoneno);

}

class Child implements Father, Mother {

	@Override
	public void printmother(String name, int age, long phoneno) {
		System.out.println("Mother Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("Phone number: " + phoneno);

	}

	@Override
	public void printfather(String name, int age, long phoneno) {
		System.out.println("Father Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("Phone number: " + phoneno);

	}
	
	public void printchild(String name,int age,String course) {
		System.out.println("Child Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("Standard: "+course);
		
//		printfather("Simon K K", 52, 9447615448L);
//		printmother("ShijiMol", 50, 9961123161L);
		
	}

}

public class Family {

	public static void main(String[] args) {
		
		Child ronald =new Child();
		ronald.printchild("Ronald", 22, "java");
		System.out.println();
		ronald.printfather("Simon K K", 53, 9447615448L);
		System.out.println();
		ronald.printmother("ShijiMol", 51, 9961123161L);
		
		
		

	}

}
