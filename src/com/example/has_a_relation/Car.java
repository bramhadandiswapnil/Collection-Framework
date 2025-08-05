package com.example.has_a_relation;

import java.util.Scanner;

public class Car {

	private String make;
	private String model; 
	private int year; 
	private Engine engine;

	public Car(String make, String model, int year) {
		super();
		this.make = make;
		this.model = model;
		this.year = year;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Engine Model: ");
		String e_model = sc.nextLine();
		System.out.print("Enter Engine Year: ");
		int engineCap = sc.nextInt();
		this.engine = new Engine(e_model, engineCap);
		sc.close();
	}



	@Override
	public String toString() {
		return "Car make: " + make + ", Model: " + model + ", Year: " + year + ", Engine: " + engine;
	}
	  
	
}
