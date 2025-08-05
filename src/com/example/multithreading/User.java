package com.example.multithreading;

public class User 
{
	private String name;
	private VaccineEligibility ve;
	private DoseBooking db;
	
	public User(String name, int age, boolean hasHealthCondition) 
	{
		super();
		this.name = name;
		
		ve = new VaccineEligibility(age, hasHealthCondition);
		db = new DoseBooking();
	}
	
	public boolean isEligible()
	{
		return ve.isEligible();
	}
	
	public void bookDose()
	{
		if(isEligible())
		{
			try
			{
				db.bookDose();
				System.out.println("Dose booked successfully for "+name);				
			}
			catch (RuntimeException e) 
			{
				System.out.println(e.getMessage()+" for "+name);
			}
		}
		else
		{
			throw new RuntimeException(name +" not eligible for the vaccine.");
		}
		
		
	}
	
	public boolean isDoseBooked()
	{
		return db.isDoseBooked();
	}
	
}