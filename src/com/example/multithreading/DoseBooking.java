package com.example.multithreading;

public class DoseBooking 
{
	private boolean booked;
	
	public boolean isDoseBooked()
	{
		return booked;
	}

	public void bookDose()
	{
	
		if(isDoseBooked())
		{
			throw new RuntimeException("Dose already booked.");
		}
			
		booked = true;		
	}
	
}