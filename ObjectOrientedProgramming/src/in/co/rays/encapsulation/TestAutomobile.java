package in.co.rays.encapsulation;

public class TestAutomobile {
	public static void main(String[]args) {
		Automobile a = new Automobile();
		a.setColor("Black");
		a.setMake("Car");
		
		System.out.println(a.getColor());
		System.out.println(a.getMake());
	}
}
