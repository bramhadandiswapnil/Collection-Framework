package com.example.multithreading;

public class Drawer extends Thread{

	  private Account account;

	public Drawer(Account account) {
		super();
		this.account = account;
	}

	@Override
	public void run() {
		int [] withdrawals = {100,200,300,400};
		
		for(int withdraw : withdrawals) {
			account.withdraw(withdraw);
			try {
				Thread.sleep(1000);
			}
			catch(InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
	}
	  
	  
}
