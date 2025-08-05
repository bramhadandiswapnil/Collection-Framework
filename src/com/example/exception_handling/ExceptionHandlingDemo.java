package com.example.exception_handling;

import java.util.Scanner;

public class ExceptionHandlingDemo {
	public static void handleExceptions(String s) {
		try {
			if(s.equalsIgnoreCase("null"))
				s=null;
		int length = s.length();
		System.out.println("Length of the input string: "+length);	
		int n = Integer.parseInt(s);
		System.out.println("Converted to integer: "+n);
		System.out.println("Uppercase version: "+s.toUpperCase());
		}
		catch(Exception e) {
			
			if(e instanceof NullPointerException ) {
				System.out.println("NullPointerException: Input is null.");
			}
			if(e instanceof NumberFormatException) {
				System.out.println("NumberFormatException: Input is not a valid integer.");
			}
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Input : ");
		String s = sc.nextLine();
		handleExceptions(s);
		sc.close();

	}

}
