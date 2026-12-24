package in.co.rays.constructor;

public class TestShape {
	public static void main(String[]args) {
		Shape s = new Shape();
		Shape s1 = new Shape(5);
		Shape s2 = new Shape(5 ,"Red");
		
		System.out.println("-----------------------");
		
		// super keyword
		Circle c = new Circle(5,"blue",6);
		
		System.out.println("-----------------------");
		
		// this keyword 
	}
}
