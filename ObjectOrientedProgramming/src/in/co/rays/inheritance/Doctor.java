package in.co.rays.inheritance;

public class Doctor extends Person {
	protected String registrationNo;
	
	public void setRegistrationNo(String registrationNo) {
		this.registrationNo = registrationNo;
	}
	public String getRegistrationNo() {
		return registrationNo;
	}
}
