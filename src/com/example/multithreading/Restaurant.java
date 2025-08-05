package com.example.multithreading;

public class Restaurant {

	private String name;
	private String order;
	private boolean isOrderReady = false;

	public Restaurant(String name) {
		super();
		this.name = name;

	}

	public synchronized void placeOrder(String order) {
		this.order = order;
		System.out.println("Waiting for order...");
		    if(order != null) {
			System.out.println("Waiter: Placed order for " + this.order);
			while(!this.isOrderReady) {
			try {
				wait();
			} catch (InterruptedException e) {

				e.printStackTrace();
			}
			}
			System.out.println("Waiter: Serving the " + this.order);
		    }

	}

	public synchronized void prepareOrder() {

		while (order == null) {
			try {
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
		
		try {
			System.out.println("Chef: Preparing " + this.order);
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Chef: " + this.order + "  is ready!");
		isOrderReady = true;
		notify();
	}

	public String getRestaurantName() {
		return name;
	}

}
