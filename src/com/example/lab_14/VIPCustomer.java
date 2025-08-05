package com.example.lab_14;

public class VIPCustomer extends Customer{

	protected double discountRate = 15.0;

	public VIPCustomer(String name) {
		super(name);
	}
	
	public void calculateBill(double... prices) {
			
	}
	
}
