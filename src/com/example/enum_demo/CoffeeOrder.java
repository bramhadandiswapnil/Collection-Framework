package com.example.enum_demo;

public class CoffeeOrder {

	 private Coffee type;
	 private Sizes size;
	 
	public CoffeeOrder(Coffee type, Sizes size) {
		super();
		this.type = type;
		this.size = size;
	}

	
	public String getOrderDetails() {
		return "CoffeeOrder [type=" + type + ", size=" + size + "]";
	}
	
	
	 
}
