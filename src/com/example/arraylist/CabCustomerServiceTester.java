package com.example.arraylist;

import java.util.Scanner;

public class CabCustomerServiceTester {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		CabCustomerService c = new CabCustomerService();
		
        while(true) {
        	System.out.println("Enter customer id :");
        	int custId = sc.nextInt();
        	System.out.println("Enter customer name");
        	String customerName = sc.nextLine();
        	customerName = sc.nextLine();
        	System.out.println("Enter pickup location");
        	String pickupLocation = sc.nextLine();
        	System.out.println("Enter drop location");
        	String dropLocation = sc.nextLine();
        	System.out.println("Enter travel distance");
        	int distance = sc.nextInt();
        	System.out.println("Enter customer mobile no.");
        	String phone = sc.nextLine();
        	phone = sc.nextLine();
        	CabCustomer  cust = new CabCustomer(custId,customerName,pickupLocation,dropLocation,distance,phone);
        	c.addCabCustomer(cust);
        	c.printBill(cust);
        	
        }
      
	}

}
