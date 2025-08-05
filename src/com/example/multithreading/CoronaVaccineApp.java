package com.example.multithreading;

public class CoronaVaccineApp 
{
	public static void main(String[] args) 
	{
		User user1 = new User("Ramesh", 55, true);
		User user2 = new User("Suresh", 14, false);
		
		
		Runnable r1 = () -> 
		{	
			try
			{
				user1.bookDose();	
			}
			catch (RuntimeException e) 
			{
				System.out.println(e.getMessage());
			}
		}; 
		
		
		Runnable r2 = () -> 
		{	
			try
			{
				user2.bookDose();		
			}
			catch (RuntimeException e) 
			{
				System.out.println(e.getMessage());
			}		
		}; 

		Thread t1 = new Thread(r1);
		Thread t2 = new Thread(r2);
		
		t1.start();
		t2.start();
		
	}

}
