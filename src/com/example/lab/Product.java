package com.example.lab;

public abstract class Product {

	private String name;
	private double price;
	private String category;
	
	
	public Product(String name, double price, String category) {
		if(name.isEmpty()) {//name.isEmpty()
			System.err.println("Product name cannot be empty or null.");
			System.exit(0);
		}
		if(price < 0) {
			System.err.println("Price cannot be negative.");
			System.exit(0);
		}
		if(category.isBlank()) {
			System.err.println("Category cannot be empty or null.");
			System.exit(0);
		}
		this.name = name;
		this.price = price;
		this.category = category;
	}
	
	public abstract void applyDiscount();
	public abstract double calculateTax();
	
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	
	@Override
	public String toString() {
		return "Product name: " + name + "\n"+ "Category: " + category + "\n"+"Price RS:"+price;
	}
	
	
	
	
}
