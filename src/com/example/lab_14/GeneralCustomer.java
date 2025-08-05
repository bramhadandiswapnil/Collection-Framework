package com.example.lab_14;

public class GeneralCustomer extends Customer{

	public GeneralCustomer(String name) {
		super(name);
	}
	
	public void calculateBill(double... prices) {
		double sum = 0;
		
		for(double price : prices) {
			
			if(price < 0) {
				System.err.println("Item price cannot be negative.");
			}
			sum = sum + price;
		}
		System.out.println("Welcome to Hyderabad Mall :");
		System.out.println("Customer: "+this.name);
		System.out.println("Total cost RS : "+sum);
		System.out.println("Discount: No discount for regular customers.");
	}

	
}
