package accessdemoOne;

public class Accessmod {
	
	private int i;
	public int j;
	protected int k;
	int l;
	
	void display() {
		System.out.println(i+j+k+l);
	}
	
	public static void mainb(String[] args) {
		
		Accessmod obj=new Accessmod();
		
		
		System.out.println(obj.i+obj.j+obj.k+obj.l);

	}

}
