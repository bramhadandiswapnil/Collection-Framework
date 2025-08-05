package com.example.lab_15;

public class UPIPayment extends Payment{

	@Override
	public void processPayment() {
		super.processPayment();
		System.out.println("Processing UPI payment");
	}

}
