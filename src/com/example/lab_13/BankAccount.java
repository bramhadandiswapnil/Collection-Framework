package com.example.lab_13;

public class BankAccount {

	protected String accountHolderName;
	protected String accountNumber;
	protected double balance;
	public static final String IFSC_CODE = "SBIHYD151285";
	
	public BankAccount(String accountHolderName, String accountNumber, double balance) {
		super();
		this.accountHolderName = accountHolderName;
		this.accountNumber = accountNumber;
		this.balance = balance;
	}
	
	public void calculateInterest() {
		
	}

	public void displayAccountDetails() {
		System.out.println("Account Holder: "+this.accountHolderName);
		System.out.println("Account Number: "+this.accountNumber);
		System.out.println("Balance RS : "+this.balance); 
		System.out.println("IFSC CODE : "+IFSC_CODE);
	}
}

