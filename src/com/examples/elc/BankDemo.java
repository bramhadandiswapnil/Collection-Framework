package com.examples.elc;

import java.util.Scanner;

import com.example.lab_day5.Bank;

public class BankDemo {

	public static void main(String[] args) {
		Bank ubi = new Bank();
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter customer name: ");
		String name = sc.nextLine();
		System.out.print("Enter customer account no: ");
		int ac = sc.nextInt();
		System.out.print("Enter customer balance no: ");
		double bal = sc.nextDouble();
		ubi.setCustomerDeatils(name, ac, bal);
		System.out.print("Enter amount to withdraw: ");
		double amount = sc.nextDouble();
		ubi.withdraw(amount);
		System.out.print("Enter amount to deposit: ");
		double amountD = sc.nextDouble();
		ubi.deposit(amountD);
		System.out.println(ubi.display());
		
		sc.close();
	}

}
