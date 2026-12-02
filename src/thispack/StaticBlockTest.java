package thispack;

public class StaticBlockTest {
	
	static {
		System.out.println("Static");
	}
	{
		System.out.println("Non static block");
	}

	public static void main(String[] args) {
		
		StaticBlockTest t1=new StaticBlockTest();
		StaticBlockTest t2=new StaticBlockTest();


	}

}
