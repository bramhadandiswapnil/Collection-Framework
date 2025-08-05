package com.example.multithreading;

class EvenThread extends Thread{

	@Override
	public void run() {
		for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                System.out.println(i + " by " + Thread.currentThread().getName());
            }
        }
	}
	
}

class OddThread extends Thread{
	@Override
	public void run() {
		for (int i = 1; i <= 100; i++) {
            if (i % 2 != 0) {
                System.out.println(i + " by " + Thread.currentThread().getName());
            }
        }
	}
}

public class TreadDemo1 {

	public static void main(String[] args) {
		EvenThread e = new EvenThread();
		e.start();
		
		try {
            e.join();
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
		
		
		System.out.println("====================================");
		OddThread o = new OddThread();
		o.start();

		
		
	}

}
