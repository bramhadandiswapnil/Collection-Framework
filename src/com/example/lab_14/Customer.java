package com.example.lab_14;

public class Customer {

	protected String name;

	public Customer(String name) {
		super();
		if(name == null) {
			System.err.println("Customer name cannot be empty.");
			System.exit(0);
		}
		this.name = name;
	}
	
	public void calculateBill(double... prices) {
		double sum = 0;
		
		for(double price : prices) {
			
			
		}
	}
	
}
