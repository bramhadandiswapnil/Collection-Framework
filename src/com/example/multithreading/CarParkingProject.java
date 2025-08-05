package com.example.multithreading;

public class CarParkingProject {

	public static void main(String[] args) {
		System.out.println("Welcome to D-Mart Parking");
		ParkingGarage pg = new ParkingGarage(5,5);
		Car c = new Car(pg,"Maruti Brezza");
		
		
	}

}
