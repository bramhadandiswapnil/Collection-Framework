package com.example.multithreading;

public class ParkingGarage {

	private int availableSpots;
	private final int MAX_SPOTS;
	
	public ParkingGarage(int availableSpots, int mAX_SPOTS) {
		super();
		this.availableSpots = availableSpots;
		MAX_SPOTS = mAX_SPOTS;
	}
	
	public synchronized void parkCar(String carName) {
		try {
			while(this.availableSpots > this.MAX_SPOTS) 
			{
				System.out.println(carName+" is waiting for a spot.");
				wait();
			}
			System.out.println(carName+" left. Available spots: "+(this.availableSpots-1));
		}
		catch(InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
	public synchronized void freeSpot() {
		notify();
	}

	public int getAvailableSpots() {
		return availableSpots;
	}
		 
}
