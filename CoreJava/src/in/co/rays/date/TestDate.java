package in.co.rays.date;

import java.text.SimpleDateFormat;
import java.util.Date;

public class TestDate {
	public static void main(String[] args)throws Exception {
		Date d = new Date(); // unformatted
		
		System.out.println(d);

		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		System.out.println(sdf.format(d));  // formatted
	}

}
