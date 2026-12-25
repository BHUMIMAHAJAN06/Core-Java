package in.co.rays.inheritance;

public class Student extends Person {
	protected String rollNo;
	protected int marks;
	
	public void setRollNo(String rollNo) {
		this.rollNo = rollNo;
	}
	public String getRollNo() {
		return rollNo;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	public int getMarks() {
		return marks;
	}
}
