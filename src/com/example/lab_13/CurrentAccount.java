package com.example.lab_13;

public class CurrentAccount extends BankAccount{
	protected double overdraftLimit = 5000.0;

	public CurrentAccount(String accountHolderName, String accountNumber, double balance) {
		super(accountHolderName, accountNumber, balance);
		checkOverdraftLimit();
	}

    public void calculateInterest() {
		System.out.println("Current accounts do not earn interest.");
		checkOverdraftLimit();
	}
    
    public void checkOverdraftLimit(){
    	System.out.println("Overdraft limit RS :"+this.overdraftLimit);
	}


}
