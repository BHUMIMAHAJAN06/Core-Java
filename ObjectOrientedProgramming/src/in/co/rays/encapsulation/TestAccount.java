package in.co.rays.encapsulation;

public class TestAccount {
	public static void main(String[]args) {
		Account a = new Account();
		
		a.setNumber("101");
		a.setAccountType("Saving");
		a.setBalance(10000);
		System.out.println(a.getNumber());
		System.out.println(a.getAccountType()); 
		System.out.println("deposited amount = "+a.deposit(1000));
		System.out.println("remaining balance = "+a.withdraw(2000));
		
	}
}
