package in.co.rays.inheritance;

public class Triangle extends Shape {
	protected int base;
	protected int height;
	
	public void setBase(int base) {
		this.base = base;
	}
	public int getBase() {
		return base;
	}
	public void setHeight(int height) {
		this.height = height;
	}
	public int getHeight() {
		return height;
	}
	@Override
	public void area() {
		// TODO Auto-generated method stub
		System.out.println(0.5*base*height);
	}
}
