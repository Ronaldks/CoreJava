package staticpack;

class Testt {
	static int num = 10;
	String name;

	static {
		num=20;
		System.out.println("inside static block");
	}

	public static void display() {
		System.out.println("Inside static method..");
//		System.out.println("Name: " + name);
		System.out.println("Num: " + num);
//		this.show();     cannot do this
	}

	void show() {
		System.out.println("HIIIII");
		System.out.println("Name: " + name);
		System.out.println("Num: " + num);
		display();

	}
}

public class StaticMethod {

	public static void main(String[] args) {
		System.out.println("Main methid started.....");
		
		
		Testt.display();

		Testt obj1=new Testt();
		obj1.show();

	}

}
