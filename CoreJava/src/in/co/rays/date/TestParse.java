package in.co.rays.date;


import java.text.SimpleDateFormat;
import java.util.Date;

public class TestParse {
	public static void main(String[] args) throws Exception {
		String d = "2026/12/12";
		System.out.println("Date is : "+d);
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
		Date date=sdf.parse(d);
		System.out.println(date);
	}

}
