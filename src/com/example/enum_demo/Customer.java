package com.example.enum_demo;

public class Customer {

	public static void main(String[] args) {
		CoffeeOrder order = new CoffeeOrder(Coffee.COLD_COFFEE, Sizes.MEDIUM);
		System.out.println(order.getOrderDetails());

	}

}
