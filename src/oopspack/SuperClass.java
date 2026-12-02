package oopspack;

class Parent{
	Parent(){
		System.out.println("i am a super class constructor");
	}
}

class Child extends Parent{
	Child(){
		super();                                   //super keyword used to refer the parent class 
		System.out.println("i am in child class  constructor");
	}
}


public class SuperClass {

	public static void main(String[] args) {
		
		Child c1=new Child();
		
		

	}

}
