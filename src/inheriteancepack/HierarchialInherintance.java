package inheriteancepack;


//parent class
class Account{
	String accountNumber;
	double balance;
	
	public Account(String accountNumber, double balance) {
		this.accountNumber = accountNumber;
		this.balance = balance;
	}
	
	void deposit(double amount) {
		balance+=amount;
		System.out.println("Deposited: "+amount+ ". Remaining Balance: "+balance);
	}
}

//derived class 1

class SavingsAccount extends Account{
	double interestRate=0.05;
	
	public SavingsAccount(String accountNumber, double balance) {
		super(accountNumber, balance);
	}
	
	void addInterest() {
		double interest=balance*interestRate;
		balance+=interest;
		System.out.println("Interest: "+interest+" Remaining balance: "+balance);
	}
}

//derived class 2

class CurrentAccount extends Account{
	double overDraftLimit=5000;
	
	public CurrentAccount(String accountNumber, double balance) {
		super(accountNumber, balance);
	}
	
	void useOverDraftLimit(double amount) {
		if(amount<=balance+overDraftLimit) {
			balance-=amount;
			System.out.println("Withdraw usig Overdraft limit. new  Balance: "+balance);
		}
		else {
			System.out.println("Overdraft limit exceeded");
		}
	}
}

//derived class 3

class LoanAccount extends Account{
	double emi;
	
	public LoanAccount(String accountNumber, double balance, double emi) {
		super(accountNumber, balance);
		this.emi = emi;
	}
	
	void payEMI(){
		balance-=emi;
		System.out.println("EMI of "+emi+" paid. Remaining balance: "+balance);
	}
}

public class HierarchialInherintance {

	public static void main(String[] args) {
		
		SavingsAccount sa=new SavingsAccount("SA123",1000);
		sa.deposit(5000);
		sa.addInterest();
		
		CurrentAccount ca=new CurrentAccount("CA123",3000);
		ca.useOverDraftLimit(2000);
		
		LoanAccount la=new LoanAccount("La123", 100000, 5000);
		la.payEMI();
	}

}
