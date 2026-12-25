package in.co.rays.inheritance;

public class Rectangle extends Shape {
	protected int length;
	protected int width;
	
	public void setLength(int length) {
		this.length = length;
	}
	public int getLength() {
		return length;
	}
	public void setWidth(int width) {
		this.width = width;
	}
	public int getWidth() {
		return width;
	}
	@Override
	public void area() {
		// TODO Auto-generated method stub
		System.out.println(length*width);
	}
}
