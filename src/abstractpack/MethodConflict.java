package abstractpack;

interface Fatherr {
	
	void print(String name, int age, long phoneno,String occupation);
}

interface Motherr {

	void print(String name, int age, long phoneno);

}

class Childd implements Fatherr, Motherr {
	
	@Override
	public void print(String name, int age, long phoneno,String occupation) {
		System.out.println("Father Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("Phone number: " + phoneno);
		System.out.println("Occupation: " + occupation);


	}

	@Override
	public void print(String name, int age, long phoneno) {
		System.out.println("Mother Name: " + name);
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

public class MethodConflict {

	public static void main(String[] args) {
		
		Childd ronald =new Childd();
		ronald.printchild("Ronald", 22, "java");
		System.out.println();
		ronald.print("Simon K K", 53, 9447615448L,"Business");
		System.out.println();
		ronald.print("ShijiMol", 51, 9961123161L);
		
		
		

	}

}
