package com.example.aggregation;

import java.util.Scanner;

public class Zomoto {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter order id: ");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter item name: ");
		String name = sc.nextLine();
		System.out.print("Enter order price: ");
		double price = sc.nextDouble();
		
		Orders orders = new Orders(id, name, price);
		
		System.out.print("Enter customer name: ");
		String custName = sc.nextLine(); 
		custName = sc.nextLine();
		System.out.print("Enter customer email: ");
		String custEmail = sc.nextLine();
		System.out.print("Enter customer address: ");
		String custAddress = sc.nextLine();
		System.out.print("Enter customer mobile no: ");
		long custMobileNo = sc.nextLong();
		
		Customer customer = new Customer(custName, custEmail, custAddress, custMobileNo, orders);
		System.out.println(customer);
		sc.close();

	}

}
