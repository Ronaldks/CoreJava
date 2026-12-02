package polymorphismPack;

class Calculator{
	void sum(int a,int b) {
		int sum=a+b;
		System.out.println("The total is: "+sum);
		
	}
	
	void sum(int a,double b) {
		double sum=a+b;
		System.out.println("The total is: "+sum);
		
	}
	
	void sum(int a, int b, double c) {
		double sum=a+b+c;
		System.out.println("The total is: "+sum);
	}
}



public class MethodOverloadingCalculator {

	public static void main(String[] args) {
		
		Calculator calc1=new Calculator();
		calc1.sum(2,2);
		calc1.sum(10, 5.5);
		calc1.sum(1, 2, 3.5);
		
	}

}
