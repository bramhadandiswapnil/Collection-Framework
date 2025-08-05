package com.example.exception_handling;

public interface Bank {

	void deposit(double amount);
	void withdraw(double amount);
	void transfer(BankAccount toAccount,double amount);
	void applyForLoan(double amount);
	double getBalance();
}
