package com.example.multithreading;

public class TreadDemo extends Thread {

    @Override
    public void run() {
        for (int i = 1; i <= 100; i++) {
            if (i % 2 != 0) {
                System.out.println(i + " by " + Thread.currentThread().getName());
            }
        }
    }

    public static void main(String[] args) {
        TreadDemo t1 = new TreadDemo(); 
        t1.start(); 

        System.out.println("=================================");
        
        try {
            t1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                System.out.println(i + " by " + Thread.currentThread().getName());
            }
        }
    }
}
