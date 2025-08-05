package com.example.lab_15;

import java.util.Scanner;

public class PaymentProcessing {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your payment choice:\n1)Credit Card\n2)Debit Card\n3)UPI");
		int choice = sc.nextInt();
		
		switch(choice) {
		case 1 : Payment payment = new CreditCardPayment();
		         //paymentGateway(payment);
		         break;
		         
		case 2 : Payment pay = new DebitCardPayment();
                // paymentGateway(pay);
		}
		
		

	}

	public void paymentGateway(Payment ...payments) {
		
	}
}
