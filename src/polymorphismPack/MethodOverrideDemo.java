package polymorphismPack;

class Doctor {

	public void treatPatient() {
		System.out.println("Doctor give general Treatment");
	}
}

class Surgeon extends Doctor {

	@Override
	public void treatPatient() {
//		super.treatPatient();
		System.out.println("Surgeon performs surgery");
	}

}

public class MethodOverrideDemo {

	public static void main(String[] args) {

		Doctor generalDoctor = new Doctor();
		Surgeon surgeon1 = new Surgeon();
		generalDoctor.treatPatient();
		surgeon1.treatPatient();

	}

}
