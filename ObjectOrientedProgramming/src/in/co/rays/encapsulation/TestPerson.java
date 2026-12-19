package in.co.rays.encapsulation;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class TestPerson {
	public static void main(String[]args) throws ParseException {
		Person p = new Person();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		
		p.setName("Radha");
		p.setAddress("Vishal Nagar, Indore");
		p.setDob(sdf.parse("06-02-2006"));
		
		System.out.println(p.getName());
		System.out.println(p.getAddress());
		System.out.println(sdf.format(p.getDob()));
		p.checkAge();
	}
}
