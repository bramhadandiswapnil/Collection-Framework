package com.example.exception_handling;

import java.util.Scanner;

public class DivisionExample {

	public static int performDivision(int a,int b) throws ArithmeticException {
		
	return a/b;
		
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter dividend : ");
		int a = sc.nextInt();
		System.out.print("Enter divisor : ");
	    int b = sc.nextInt();
	    
		try 
	    {
			System.out.println("Result of division: "+performDivision(a,b));
		}
		catch(ArithmeticException e)
		{
			System.out.println("ArithmeticException caught: Division by zero: dividend="+a+" divisor="+b);
		}
	   sc.close();
	}

}
