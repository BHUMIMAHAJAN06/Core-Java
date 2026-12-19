package in.co.rays.encapsulation;

public class Account {
	private String number;
	private String accountType;
	private double balance;
	
	public void setNumber(String number) {
		this.number = number;
	}
	public String getNumber() {
		return number;
	}
	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}
	public String getAccountType() {
		return accountType;
	}
	public void setBalance(double balance) {
		this.balance=balance;
	}
	public double getBalance() {
		return balance;
	}
	public double deposit(double amount) {
		balance = balance + amount;
		return balance;
	}
	public double withdraw(double amount){
		if(amount>0 && amount<=balance) {
			balance = balance - amount;
		}
		else {
			System.out.println("Insufficient Balance");
		}
		return balance;
	}
	
}
