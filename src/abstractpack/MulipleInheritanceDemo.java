package abstractpack;


interface printable {
	
	void print();
	
}

interface showable{
	
	void show();
}


class Demo implements printable,showable{

	@Override
	public void show() {
		System.out.println("Hello from show method");
		
	}

	@Override
	public void print() {
		System.out.println("hello from print method");
		
	}
	
	
}


public class MulipleInheritanceDemo {

	public static void main(String[] args) {
		
		Demo d1=new Demo();
		d1.show();
		d1.print();
		
		
		

	}

}
