package com.example.lab_13;

import java.util.Scanner;

public class BankApplication {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please select the Account Type :\r\n"
				+ "        1) Saving Account\r\n"
				+ "        2) Current Account\r\n"
				+ "        3) Fixed Deposit Account");
		int choice = sc.nextInt();
		
		switch(choice)
		{
			case 1: System.out.print("Enter account Holder Name :");
			String name = sc.nextLine();
			name = sc.nextLine();
			System.out.print("Enter account Number :");
			String acNumber= sc.nextLine(); 
			System.out.print("Enter the Amount :");
			double amount = sc.nextDouble();
			
			BankAccount bank = new SavingsAccount(name, acNumber, amount);
			bank.displayAccountDetails();
			bank.calculateInterest();
			break;
			
			case 2: System.out.print("Enter account Holder Name :");
			String cName = sc.nextLine();
			cName = sc.nextLine();
			System.out.print("Enter account Number :");
			String cAcNumber= sc.nextLine(); 
			System.out.print("Enter the Amount :");
			double cAmount = sc.nextDouble();
			
			bank = new CurrentAccount(cName,cAcNumber,cAmount);
			bank.displayAccountDetails();
			bank.calculateInterest();
			break;
			
			case 3: System.out.print("Enter account Holder Name :");
			String fdName = sc.nextLine();
			fdName = sc.nextLine();
			System.out.print("Enter account Number :");
			String fdAcNumber= sc.nextLine(); 
			System.out.print("Enter the Amount :");
			double fdAmount = sc.nextDouble();
			System.out.println("Enter the deposit term [For How many years you want to deposit] :");
			int depositTerm = sc.nextInt();
			bank = new FixedDepositAccount(fdName,fdAcNumber, fdAmount,depositTerm);
			bank.displayAccountDetails();
			bank.calculateInterest();
			break;
			
			default: System.out.println("Invalid Choice");
			
		}
	}

}
