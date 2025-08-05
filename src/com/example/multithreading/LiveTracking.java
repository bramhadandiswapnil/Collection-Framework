package com.example.multithreading;

public class LiveTracking extends Thread{

	@Override
	public void run() {
		for(int i = 1; i<= 5;i++) {	
		int p = 20;
		try {
			Thread.sleep(1500);
		}
		catch(InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Updating ride location... "+(p*i)+" completed");
	}
		System.out.println("Ride completed!");
	}
	
}
