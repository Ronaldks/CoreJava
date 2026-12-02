package innerclasspack;


class Outerrr{
	int count=10;
	//here we create the inner class object form outer class and from main method we create an outer class object and call a method
	public void display() {
		System.out.println("Executing outer methodss");
		Inner in=new Inner();
		in.show();
	}
	
	class Inner{
		public void show() {
			System.out.println("inside inner class- using count "+count);
			
		}
	}
}


public class MemberInnerClassTest {

	public static void main(String[] args) {
		//creating outer object
		Outerrr out=new Outerrr();
		out.display();

	}

}
