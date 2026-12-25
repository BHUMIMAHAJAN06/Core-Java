package in.co.rays.constructor;

public class Circle extends Shape {
	private int radius;
	
	public Circle(int radius, String color, int borderWidth) {
		super(borderWidth,color);
		
		System.out.println(radius);
	}
}
