package in.co.rays.constructor;

public class Shape {
	protected int borderWidth;
	protected String colour;
	
	public Shape() {
		System.out.println("Default constructor");
	}
	public Shape(int borderWidth) {
		this();
		this.borderWidth = borderWidth;
		System.out.println(borderWidth);
	}
	public Shape(int borderWidth,String colour) {
		this(borderWidth);                     // jo parameter pass karte hai uska constructor call karta hai
		this.colour = colour;
		System.out.println(colour);
	}
	
}
