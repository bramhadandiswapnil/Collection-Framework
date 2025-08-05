package com.example.lab_13;

public class SavingsAccount extends BankAccount{

	protected double interestRate = 4.0;

	public SavingsAccount(String accountHolderName, String accountNumber, double balance) {
		super(accountHolderName, accountNumber, balance);
	}
	
    public void calculateInterest() {
		double interest = (this.balance * this.interestRate)/100;
		System.out.println("Savings Account Interest RS :"+interest);
	}
    
}
