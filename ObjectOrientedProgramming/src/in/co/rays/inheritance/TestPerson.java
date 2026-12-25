package in.co.rays.inheritance;

public class TestPerson {
	 public static void main(String[]args) {
		 Businessman b = new Businessman();
		 b.setIncome(10000);
		 System.out.println(b.getIncome());
		 Doctor d = new Doctor();
		 d.setRegistrationNo("101");
		 System.out.println(d.getRegistrationNo());
		 Student s = new Student();
		 s.setRollNo("1024");
		 s.setMarks(90);
		 System.out.println(s.getRollNo());
		 System.out.println(s.getMarks());
	 }
}
