package innerclasspack;


abstract class Myabstract{
	
	public abstract void display();
}

//instead of inherting a  subclass by using anonymous class we can crate an obj of the abstract class in the mainmentod where the inherited class will be hidden or anonymous



public class AnonymousInner {

	public static void main(String[] args) {
		
		Myabstract abs=new Myabstract() {
			
			@Override
			public void display() {
				
				System.out.println("Hello World");
			}
		};
		
		abs.display(); 

	}

}
