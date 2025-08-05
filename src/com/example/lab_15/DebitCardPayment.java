package com.example.lab_15;

public class DebitCardPayment extends Payment{

	@Override
	public void processPayment() {
		super.processPayment();
		System.out.println("Processing Debit Card payment");
	}

}
