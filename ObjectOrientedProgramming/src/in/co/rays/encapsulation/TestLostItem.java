package in.co.rays.encapsulation;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class TestLostItem {
	public static void main(String[]args) throws ParseException {
		LostItem l = new LostItem();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yy");
		l.setId(01);
		l.setItemName("bottle");
		l.setItemColour("black");
		l.setLocation("Auditorium");
		l.setDate(sdf.parse("12-12-26"));
		l.setNumber(8871100347l);
		
		System.out.println(l.getId());
		System.out.println(l.getItemName());
		System.out.println(l.getItemColour());
		System.out.println(l.getLocation());
		System.out.println(sdf.format(l.getDate()));
		System.out.println(l.getNumber());
	}

}
