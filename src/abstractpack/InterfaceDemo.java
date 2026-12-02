package abstractpack;

interface Paymentmethods {

	void checkout(double amount, String paymentAPI);
}

class GooglePay implements Paymentmethods {

	public void checkout(double amount, String paymentAPI) {

		System.out.println("Paid Rs: " + amount + " using google pay: " + paymentAPI);

	}
}

class CreditCard implements Paymentmethods {
	public void checkout(double amount, String paymentAPI) {
		System.out.println("Paid Rs: " + amount + " using credit card: " + paymentAPI);

	}
}

class PhonePe implements Paymentmethods {
	public void checkout(double amount, String paymentAPI) {
		System.out.println("Paid Rs: " + amount + " using phone pe: " + paymentAPI);

	}
}

public class InterfaceDemo {

	public static void main(String[] args) {

		Paymentmethods creditCard = new CreditCard();        //upcasting
		creditCard.checkout(5000, "credit-card-number,user-name,cvv,exp-date");  

		Paymentmethods gpay = new GooglePay();
		gpay.checkout(4000, "gpay-mobile-number,pin");

		Paymentmethods phonepe = new PhonePe();
		phonepe.checkout(3000, "phonepe number,pin");
		
		GooglePay gp=new GooglePay();    //normal obj creation
		gp.checkout(1000, "blabhhh");
	}

}
