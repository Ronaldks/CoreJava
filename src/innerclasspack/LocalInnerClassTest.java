package innerclasspack;

class OuterDemo{
	int count=10;
	static int no=34;
	
	public void display() {
		for(int i=1;i<=5;i++) {
			class LocalInner{
				public void show() {
					System.out.println("Inside inner class- using count "+count);
					count+=1;
					System.out.println("Inside inner Class-using static variable "+no);
				}
			}
			LocalInner in=new LocalInner();
			in.show();
		}
	}
}


public class LocalInnerClassTest {

	public static void main(String[] args) {
		
		OuterDemo ot=new OuterDemo();
		ot.display();

	}

}
