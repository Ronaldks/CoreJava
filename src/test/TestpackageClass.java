package test;
//import packagetest.*;
//import packagetest.PackageClass;

public class TestpackageClass {

	public static void main(String[] args) {
		
	//PackageClass packageClass=new PackageClass();
	//packageClass.displayTest("Hello Java");
		
		packagetest.PackageClass obj=new packagetest.PackageClass();    //this is another import method using fully qualified name
		obj.displayTest("Hello Wolrddd");

	}

}
