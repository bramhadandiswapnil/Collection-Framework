package com.example.multithreading;

public class Depositor extends Thread{

	private Account account;

	public Depositor(Account account) {
		super();
		this.account = account;
	}

	@Override
	public void run() {
		int [] deposits = {100,20,300,40};
		
		for(int deposit : deposits) {
			account.deposit(deposit);
			try {
				Thread.sleep(1000);
			}
			catch(InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
	}
	
}
