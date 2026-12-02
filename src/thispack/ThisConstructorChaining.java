package thispack;


class Studenttt{
	int rollNo;
	String name;
	
	Studenttt(){
		this(23,"Arun");
	}
	
	Studenttt(int rollNo){
		this(rollNo,"Diya");
	}
	
	Studenttt(int rollNo,String name){
		this.rollNo=rollNo;
		this.name=name;
	}
	void showDetails() {
		System.out.println(rollNo+ " "+name);
	}
	
}



public class ThisConstructorChaining {

	public static void main(String[] args) {
		
		Studenttt objOne=new Studenttt();
		objOne.showDetails();
		
		Studenttt objTwo=new Studenttt(50);
		objTwo.showDetails();
		
		Studenttt objThree=new Studenttt(100,"ronald");
		objThree.showDetails();

	}

}
