package com.example.exception_handling;

public class BankAccount implements Bank{

	private long accountNumber;
	private double balance;
	
	public BankAccount(long accountNumber, double balance) {
		super();
		this.accountNumber = accountNumber;
		this.balance = balance;
	}

	@Override
	public void deposit(double amount) {
		if(amount<0) {
			try {
			throw new InvalidAmountException("Invalid amount");
			}
			catch(InvalidAmountException e) {
				System.out.println(e);
			}
		}
		else {
			this.balance=this.balance+=amount;
			System.out.println("Deposit successful. New balance: "+this.balance);
		}
		
	}

	@Override
	public void withdraw(double amount) {
	
		if(amount > this.balance) {
			try {
				throw new InsufficientFundsException("Insufficient balance");
			}
			catch(InsufficientFundsException e) {
				System.out.println(e);
			}
			
		}
		else if(amount <=0) {
			try {
			throw new InvalidAmountException("Invalid amount");
			}
			catch(InvalidAmountException e) {
				System.out.println(e);
			}
		}
		else {
			this.balance -=amount;
			System.out.println("Withdraw successful. New balance: "+this.balance);
		}
	}

	@Override
	public void transfer(BankAccount toAccount, double amount) {
		
		if(amount > this.balance) {
			try {
			throw new InsufficientFundsException("Insufficient balance");
			}
			catch(InsufficientFundsException e) {
				System.out.println(e);
			}
		}
		else if(toAccount == null) {
			try {
		    throw new AccountNotFoundException("Account not found");
			}
			catch(AccountNotFoundException e) {
				System.out.println(e);
			}
		}
		else if(amount <=0) {
			try {
			throw new InvalidAmountException("Invalid amount");
			}
			catch(InvalidAmountException e) {
				System.out.println(e);
			}
		}
		else {
			toAccount.balance+=amount;
			this.balance-=amount;
			System.out.println("Amount transfer successfully to :"+ toAccount);
		}
	}

	@Override
	public void applyForLoan(double amount) {
		if(amount > 50000) {
			try {
				throw new LoanNotAllowedException("Loan is not allowed for this amount");
			}
			catch(LoanNotAllowedException e) {
				System.out.println(e);
			}
			
		}
		else if(amount <= 0){
			try {
			throw new InvalidAmountException("Invalid amount");
			}
			catch(InvalidAmountException e) {
				System.out.println(e);
			}
		}
		else {
			System.out.println("Loan is allowed");
		}
	}

	@Override
	public double getBalance() {
		return this.balance;
	}
	
	
}
