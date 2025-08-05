package com.example.multithreading;

public class RestaurantSystem {

	public static void main(String[] args) {
		Restaurant r = new Restaurant("KFC");
		System.out.println("Welcome to " + r.getRestaurantName() + " Restaurant!!!");
		Waiter waiter = new Waiter(r);
		waiter.acceptOrder("fried chicken");
		waiter.start();
		Chef chef = new Chef(r);
		chef.start();
	}

}
