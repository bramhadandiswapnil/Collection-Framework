package com.example.multithreading;

public class Account {

	private int balance = 0; 
	
	public synchronized void withdraw(int amount) {
		while(amount > this.balance) {
			try {
				System.out.println("Insufficient balance :"+this.balance);
				wait();
			}
			catch(InterruptedException e) {
				
			}
		}
		this.balance = this.balance - amount;
		notify();
		System.out.println(amount+" is successfully withdraw..\nUpdated balance after withdraw: "+this.balance);
	}
	
	public synchronized void deposit(int amount) {
	
		this.balance = this.balance + amount;
		System.out.println(amount+" is successfully deposited..\nUpdated balance after deposit: "+this.balance);
		notify();
	}
	
}
