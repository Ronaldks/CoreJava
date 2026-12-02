package innerclasspack;


class OuterClass{
	private static int count=10;
	boolean flag=true;
	
	//'''''static inner class this depends on the class '''''
	
	public static class StaticNested{
		static int no=23;
		float total=456.7f;
		
		public void display() {
			System.out.println("static variable of outer class"+count);
			show();
		}
	}
	
	//===============================
	
	public void showOuter() {
		System.out.println("Inside outer class method- using count"+count);
	}
	public static void show() {
		System.out.println("Inside outer class show method");
	}
}

public class StaticNestedInnerClassDemo {

	public static void main(String[] args) {
		
		//to access static outer class data we can create only inner class object
		OuterClass.StaticNested sn=new OuterClass.StaticNested();
		sn.display();
		
		//to access outer class data
		OuterClass oc=new OuterClass();
		oc.showOuter();
		
		
	}

}
