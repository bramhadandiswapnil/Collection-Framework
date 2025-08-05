package com.example.lab16;

import java.util.Scanner;

public class PaymentGateway {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your total bill Amount :");
		double amount = sc.nextDouble();
		
		System.out.println("Choose Payment Method:\n1. Credit Card\n2. Debit Card\n3. UPI");
		
		int choice = sc.nextInt();
		
		Payment p = null;
		
		ShoppingCart sp = new ShoppingCart(amount);
		
		
		switch(choice) {
		case 1 : p= new CreditCardPayment("MR. Ravi");
		        sp.checkout(p);
		        sp.cancelOrder(p);
		     break;
		case 2 : p = new DebitCardPayment("State Bank of India");
		        sp.checkout(p);
                sp.cancelOrder(p);
		    break;
		case 3 :p= new UPIPayment("reach_scott@upi");
		        sp.checkout(p);
                sp.cancelOrder(p);
		    break;
		default : System.out.println("Invalid choice");
		}
		sc.close();

	}

}
