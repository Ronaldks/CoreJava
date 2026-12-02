package thispack;

class Current{
	public Current getDisplay() {
		System.out.println("broo");
		return this;  //this return the instance of the class which is the object (obj1)
	}
	public void print() {
		System.out.println("Hi");
	}
}

public class ThisReturnCurrentInstance {

	public static void main(String[] args) {
		
		Current obj1=new Current();
		obj1.getDisplay().print();

	}

}
