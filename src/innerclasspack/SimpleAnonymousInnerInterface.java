package innerclasspack;

interface MyInter{
	public void display();
}


public class SimpleAnonymousInnerInterface {

	public static void main(String[] args) {
		
		MyInter mine=new MyInter() {
			
			@Override
			public void display() {
				
				System.out.println("Anonymous inner class using interface");
			}
		};
		
		mine.display();
		
	}

}
