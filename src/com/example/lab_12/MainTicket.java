package com.example.lab_12;

public class MainTicket {

	public static void main(String[] args) {
		VipTicket vipTicket = new VipTicket("VIP Concert", 201, 100.0, "Backstage Access");
		System.out.println(vipTicket);
		
		StudentTicket studentTicket = new StudentTicket("Student Event", 301, 30.0, true);
		System.out.println(studentTicket);

	}

}
