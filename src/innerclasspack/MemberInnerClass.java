package innerclasspack;


class Outer{
	int age=21;
	int count=100;
	static int pin=676509;
	

///////////////////////////////this is a member inner class which depends on the object///////////////////	
	class Inner{
		String name="Aju";
		void show() {
			System.out.println("I am "+name+" and my phnumber is 9656690118");
			System.out.println("I am " +age+" years old");
			//display();
		}
	}
	void display() {
		System.out.println("My pincode is: "+pin);
	}
	
}

//////////////////////////////////////////////////


public class MemberInnerClass {

	public static void main(String[] args) {
		//for accessing member inner class we need to create both outer class and inner class object
		Outer obj=new Outer();
		obj.display();
		
		
		//create an inner class object
		
		Outer.Inner inObj= obj.new Inner();
		inObj.show();
		
	}

}
