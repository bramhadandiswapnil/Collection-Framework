package com.example.multithreading;

public class ATMMachine {

	public static void main(String[] args) {
		Account ac = new Account();
		Drawer drawer = new Drawer(ac);
		Depositor depositor = new Depositor(ac);
		
		drawer.start();
		
		depositor.start();
	}

}
