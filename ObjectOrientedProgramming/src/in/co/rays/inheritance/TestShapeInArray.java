package in.co.rays.inheritance;

public class TestShapeInArray {
	public static void main(String[] args) {
		Shape[]shape = new Shape[3];
		
		shape[0] = new Circle();
		shape[1] = new Rectangle();
		shape[2] = new Triangle();
		Circle c = (Circle)shape[0];
		c.setRadius(78);
		c.setBorderWidth(15);
		Rectangle r = (Rectangle)shape[1];
		r.setLength(10);
		r.setBorderWidth(12);
		r.setWidth(2);
		Triangle t = (Triangle)shape[2];
		t.setBase(5);
		t.setHeight(10);
		t.setBorderWidth(20);
		
		for(int i=0; i<shape.length;i++) {
			System.out.println(shape[i].getBorderWidth());
			System.out.println(shape[i].getColor());
			shape[i].area();
			System.out.println("================================");

		}
	}
}
