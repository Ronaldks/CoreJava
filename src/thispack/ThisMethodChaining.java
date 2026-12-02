package thispack;


class CurrentClass{
	public void displayRollNo(int rollNo,String name,String stream) {
		System.out.println(rollNo);
		this.displayName(name,stream);
	}
	
	void displayName(String name,String stream) {
		System.out.println(name);
		this.displayStream(stream);
	}
	void displayStream(String stream) {
		System.out.println(stream);
	}
	
	
}


public class ThisMethodChaining {

	public static void main(String[] args) {
		
		CurrentClass obj1=new CurrentClass();
		obj1.displayRollNo(23, "diya", "CS");

	}

}
