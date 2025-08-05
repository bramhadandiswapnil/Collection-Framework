package com.example.lab;

public class DigitalProduct extends Product{

	private String licenseKey;
	
	public DigitalProduct(String name, double price, String category, String licenseKey) {
		super(name, price, category);
		this.licenseKey = licenseKey;
	}

	@Override
	public void applyDiscount() {
		double dis = super.getPrice()*10/100;
		System.out.println("Discount applied : "+dis);
		System.out.println("New Price :"+(super.getPrice()-dis));
	}

	@Override
	public double calculateTax() {
		double dis = super.getPrice()*10/100;
		double updatedPrice = super.getPrice()-dis;
		return updatedPrice * 5/100;
	}

	
	@Override
	public String toString() {
		return "Digital product:"+"\n"+super.toString()+"\n"+"LicenseKey: " + licenseKey;
	}

	

	

}
