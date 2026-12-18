package in.co.rays.encapsulation;

public class TestAccount {
	public static void main(String[]args) {
		Account a = new Account();
		
		a.setNumber("101");
		a.setAccountType("Saving");
		
		System.out.println(a.getNumber());
		System.out.println(a.getAccountType()); 
		
	}
}
