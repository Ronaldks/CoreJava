package encapsulationpack;

public class Studentt {
	private int rollNo;
	private String name;
	private int age;

	public Studentt(String name, int rollNo, int age) { //we can pass values using constuctors or using setter methods or using hardcoding the the  values to the  vsribales
		this.rollNo = rollNo;
		this.name = name;
		this.age = age;
	}

	public int getRollNo() {  //getter
		return rollNo;
	}

	public void setRollNo(int rollNo) {   //setter
		this.rollNo = rollNo;
	}

	public String getName() { //getter
		return name;
	}

	public void setName(String name) {  //setter
		this.name = name;
	}

	public int getAge() {  //getter
		return age;
	}

	public void setAge(int age) {   //setter
		this.age = age;
	}
}
