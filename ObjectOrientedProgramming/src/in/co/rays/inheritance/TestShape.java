package in.co.rays.inheritance;

public class TestShape {
	public static void main(String[] args) {

	
	
		Shape s = new Circle();
		
		Circle c = (Circle)s;
	c.setRadius(8);
	s.area();

	}
}
