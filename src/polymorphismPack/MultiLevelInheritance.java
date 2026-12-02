package polymorphismPack;

class Bank{
	double balance=10000;
	
	public void checkBalance() {
		System.out.println("Remaining Balance: "+balance);
	}
}

class MyAccount extends Bank{
	
	@Override     //here we overide the method checkbalance() and modified it now it perform other function 
	public void checkBalance() {
		super.checkBalance();
		System.out.println("Thank you for banking with us!!");
		
	}
	
	void deposit(int amount) {
		balance+=amount;
		System.out.println("Deposit performed!!!");
		checkBalance();
	}
	
	void withdraw(int amount) {
		if(amount<=balance) {
			balance-=amount;
			System.out.println("withdraw performed!!!");
			checkBalance();
		}
		else {
			System.out.println("Cant perform operation");
			
		}
	}
	
	void payEMI(int installment) {
		balance-=installment;
		System.out.println("EMI paid successfully");
		checkBalance();
	}
	

	

}

//class Deposit extends Bank{
//	double amount;
//	
//	public Deposit(double amount) {
//		super();
//		this.amount = amount;
//	}
//	
//	public void DepositAmount() {
//		balance+=amount;
//	}
//	@Override
//	public void checkBalance() {
//		super.checkBalance();
//	}
//	
//}
//
//
//class Withdraw extends Bank{
//	double withdrawAmount;
//	
//	public Withdraw(double withdrawAmount) {
//		super();
//		this.withdrawAmount = withdrawAmount;
//	}
//	
//	public void withdrawal() {
//		if (withdrawAmount<balance) {
//			balance-=withdrawAmount;
//			System.out.println("Witdraw successfull!!1");
//			
//		}
//		else {
//			System.out.println("Operation cant perform.No enough balance!!!");
//		}
//	}
//	@Override
//	public void checkBalance() {
//		super.checkBalance();
//	}
//	
//}
//
//class EMI extends Bank{
//	double emi=1000;
//	
//	public EMI(double emi) {
//		super();
//		this.emi = emi;
//	}
//	
//	public void payemi() {
//		balance-=emi;
//		System.out.println("EMI Paid of:"+emi);
//	}
//	
//	@Override
//	public void checkBalance() {
//		super.checkBalance();
//	}
//}
//



public class MultiLevelInheritance {

	public static void main(String[] args) {
		
		MyAccount account1=new MyAccount();
		account1.checkBalance();
		
		System.out.println("=======");
		
		account1.deposit(2000);
//		account1.checkBalance();
		
		System.out.println("======");
		
		account1.withdraw(2000);
//		account1.checkBalance();
		
		System.out.println("=======");
		
		account1.payEMI(1000);
//		account1.checkBalance();
		
		
		

	}

}
