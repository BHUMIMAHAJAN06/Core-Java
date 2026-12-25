package in.co.rays.encapsulation;

import java.util.Date;

public class LostItem {
	private int id;
	private String itemName;
	private String itemColour;
	private String location;
	private Date date;
	private long number;
	
	public void setId(int id) {
		this.id = id;
	}
	public int getId() {
		return id;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	public String getItemName() {
		return itemName;
	}
	public void setItemColour(String itemColour) {
		this.itemColour = itemColour;
	}
	public String getItemColour() {
		return itemColour;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getLocation() {
		return location;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public Date getDate() {
		return date;
	}
	public void setNumber(long number) {
		this.number = number;
	}
	public long getNumber() {
		return number;
	}
}
