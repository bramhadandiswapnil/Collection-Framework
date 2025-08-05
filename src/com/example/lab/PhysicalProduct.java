package com.example.lab;

public class PhysicalProduct extends Product{
	
	private double shippingWeight;
	
	public PhysicalProduct(String name, double price, String category, double shippingWeight) {
		super(name, price, category);
		this.shippingWeight = shippingWeight;
	}

	@Override
	public void applyDiscount() {
		double dis = super.getPrice()*15/100;
		System.out.println("Discount applied : "+dis);
		System.out.println("New Price :"+(super.getPrice()-dis));
	}

	@Override
	public double calculateTax() {
		double dis = super.getPrice()*15/100;
		double updatedPrice = super.getPrice()-dis;
		return updatedPrice * 8/100;
	}
	
	public double calculateShippingCost() {
		
		return shippingWeight * 5;
		
	}

	@Override
	public String toString() {
		return "Physical Product:"+"\n"+super.toString()+"\n"+"Shipping Weight:" + shippingWeight;
	}

	


}
