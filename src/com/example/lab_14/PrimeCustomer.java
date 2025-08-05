package com.example.lab_14;

public class PrimeCustomer extends Customer{

	protected double discountRate = 10.0;

	public PrimeCustomer(String name) {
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
		double dis = sum * this.discountRate/100;
		System.out.println("Welcome to Hyderabad Mall :");
		System.out.println("Customer: "+this.name);
		System.out.println("Total cost RS : "+sum);
		System.out.println("Discount RS :"+dis);
		System.out.println("Final amount RS :"+(sum-dis));
	}
	
	
}
