package com.example.has_a_relation;

import java.util.Scanner;

public class TestCar {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter car make: ");
		String make = sc.nextLine();
		System.out.print("Enter car model: ");
		String model = sc.nextLine();
		System.out.print("Enter car year: ");
		int year = sc.nextInt();
		Car car = new Car(make, model, year);
		System.out.println(car);
		sc.close();
	}

}
