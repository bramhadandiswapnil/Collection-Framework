package com.examples.elc;

import java.util.Scanner;

import com.example.lab_day6.Car;

public class CarDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Model name: ");
		String model = sc.nextLine();
		System.out.print("Enter Model year: ");
		int year = sc.nextInt();
		System.out.print("Enter Model price: ");
		double price = sc.nextDouble();
		new Car(model,year,price);
		sc.close();

	}

}
