package innerclasspack;

class Out{
	String name="Appu";
	static String course="MBA";
	
	
	void display() {
		String gender="Male";
		System.out.println("===My Details");
		// creating a local inner class
		class Inner{
			int age=21;
			static int year=2023;
			
			void show() {
				System.out.println("Name: "+name);
				System.out.println("Gender: "+gender);
				System.out.println("Course: "+course);
				System.out.println("Age: "+age);
				System.out.println("Year: "+year );
			}
		}
		//creating an inner class object
		Inner in=new Inner();
		in.show();
	}
}

public class LocalInnerClass {

	public static void main(String[] args) {
		
		Out out=new Out();
		out.display();
	}

}
