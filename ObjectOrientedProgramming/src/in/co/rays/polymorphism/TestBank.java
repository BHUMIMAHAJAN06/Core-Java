package in.co.rays.polymorphism;

public class TestBank {
	public static void main(String[]args) {
		AxisBank a = new AxisBank();
		System.out.println(a.interestRate());
		System.out.println(a.getName());
		
		HDFCBank h = new HDFCBank();
		System.out.println(h.interestRate());
		System.out.println(h.getName());
		
		ICICIBank i = new ICICIBank();
		System.out.println(i.interestRate());
		System.out.println(i.getName());
	}
}
