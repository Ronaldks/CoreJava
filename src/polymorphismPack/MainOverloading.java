package polymorphismPack;

public class MainOverloading {
	
	public static void main(int num) {
		System.out.println("Overloaded main with int: "+num);
	}
	
	public void main(String message) {
		System.out.println("Overloaded with String: "+message);
	}
	
	public static double main() {
		return 3.14;
	}

	public static void main(String[] args) {
		
		MainOverloading m1=new MainOverloading();
		main(3);
		m1.main("Hello");
		System.out.println("Overloaded pi value: "+main());
		
		

	}

}
