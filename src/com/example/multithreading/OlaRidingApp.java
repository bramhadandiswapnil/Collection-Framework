package com.example.multithreading;

public class OlaRidingApp {

	public static void main(String[] args) throws InterruptedException {
		RideRequest r = new RideRequest();
		DriverAssignment d = new DriverAssignment();
		FareCalculation fc = new FareCalculation();
		LiveTracking lt = new LiveTracking();
		PaymentProcessing pp = new PaymentProcessing();
		RatingSystem rs = new RatingSystem();
		
		r.start();
		fc.start();
		r.join();
		
		d.start();
		d.join();
		
		lt.start();
		lt.join();
		
		pp.start();
		pp.join();
		
		rs.start();
		
}
}