package thispack;

class Demo{
	Test test;
	
	Demo(Test test){
		this.test=test;
		System.out.println(test);
		test.methodFromTest();
	}
	
	void show() {
		System.out.println(test.course+ " is also simple");
		
	}
}


class Test{
	String course="python";
	Test(){
		System.out.println("hi");
		Demo d=new Demo(this);
		d.show();
		
	}
	
	void methodFromTest() {
		System.out.println("Welcome to java programming");
		
		
	}
}




public class ThisConstructorParameter {

	public static void main(String[] args) {
		
		Test obj=new Test();
		
	}

}
