package in.co.rays.inheritance;

public class Circle extends Shape {
	protected float radius;
	
	public void setRadius(float radius) {
		this.radius = radius;
	}
	public float getRadius() {
		return radius;
	}
	@Override
	public void area() {
		// TODO Auto-generated method stub
		System.out.println(Math.PI*radius*radius);
	}

}
