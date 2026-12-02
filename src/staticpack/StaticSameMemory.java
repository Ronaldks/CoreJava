package staticpack;

class Test{
	static int num=0;
	
	Test(){
		num=num+10;
	}
	
	public void printvalue() {
		System.out.println("Number: "+num);
	}
}





public class StaticSameMemory {

	public static void main(String[] args) {
		Test obj1=new Test();
		obj1.printvalue();
		Test obj2=new Test();
		obj2.printvalue();
		Test obj3=new Test();
		obj3.printvalue();
		
		

	}

}
