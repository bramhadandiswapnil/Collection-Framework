package com.example.lab_13;

public class FixedDepositAccount extends BankAccount{

	protected double interestRate = 6.5;
    protected int depositTerm;
    
	public FixedDepositAccount(String accountHolderName, String accountNumber, double balance, int depositTerm) {
		super(accountHolderName, accountNumber, balance);
		this.depositTerm = depositTerm;
	}
	
	public void calculateInterest() {
		double interest = (this.balance *this.depositTerm*this.interestRate)/100;
		System.out.println("Fixed Deposit Interest for "+this.depositTerm+" years RS :"+interest);
	}
    
    
	
}
