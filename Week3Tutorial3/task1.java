package Week3Tutorial3;

class BankAccount{
	private String accountNumber;
	private float balance;
	
	public void setAccountNumber(String accountNumber){
		this.accountNumber = accountNumber;
	}
	
	public String getAccountNumber() {
		return accountNumber;
	}
	
	public void setBalance(float balance) {
		if (balance >= 0) {
			this.balance = balance;
		}else {
			System.out.println("Invalid Balance");
		}}
	
	public float getBalance() {
		return balance;
	}
	
	public void deposit(float amount) {
		if(balance >= 0 && amount >= 0) {
			balance += amount;
			System.out.println("Deposited Amount: "+ amount);
			System.out.println();
		}else {
			System.out.println("invalid amount");
		}
	}
	
	public void withdraw(float amount) {
		if(amount <= balance && amount >= 0) {
			balance -= amount;
			System.out.println("Withdrawn Amount: "+ amount);
			System.out.println();
		}else {
			System.out.println("invalid amount");
		}
	}
}

public class task1 {

	public static void main(String[] args) {
		
		BankAccount b = new BankAccount();
		b.setAccountNumber("021214239849234");
		b.setBalance(0);
		
		b.deposit(40000);
		b.withdraw(2000);
		
		System.out.println("Account Number: "+b.getAccountNumber());
		System.out.println("Total Balance: "+b.getBalance());
		
	}

}
