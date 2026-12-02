package packagetwo;
import static packageone.UtilityFirst.COURSE_NAME;   //this is static import
import static packageone.UtilityFirst.square;

public class TestFirst {

	public static void main(String[] args) {
		System.out.println(COURSE_NAME);
		//accessing static variable
		System.out.println(square(5));

	}

}
