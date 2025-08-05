package com.example.lab_12;

public class VipTicket extends Ticket{

	private String specialAccess;

	public VipTicket(String eventName, int seatNumber, double price, String specialAccess) {
		super(eventName, seatNumber, price);
		this.specialAccess = specialAccess;
	}

	public String getSpecialAccess() {
		return specialAccess;
	}

	public void setSpecialAccess(String specialAccess) {
		this.specialAccess = specialAccess;
	}

	@Override
	public String toString() {
		return "Vip Ticket "+"\n"+super.toString() + "\n"+"Special Access: " + specialAccess+"\n";
	}
	

	
	
}
