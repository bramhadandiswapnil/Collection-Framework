package com.example.multithreading;

public class Car implements Runnable{
	
	private ParkingGarage garage;
	private String carName;
	
	public Car(ParkingGarage garage, String carName) {
		super();
		this.garage = garage;
		this.carName = carName;
	}




	@Override
	public void run() {
		
	}

}
