package com.example.lab_day3;

import java.util.Scanner;

public class Dog1 {
    String name;
    double height;
    int age;
    
    public void setDogInformation(){
    	Scanner sc = new Scanner(System.in);
    	System.out.print("Enter Dog name: ");
    	name = sc.nextLine();
    	System.out.print("Enter Dog height: ");
    	height = sc.nextDouble();
    	System.out.print("Enter Dog age: ");
    	age = sc.nextInt();
    	sc.close();
    }
    
    public void getDogInformation() {
    	System.out.println("Dog name is: "+name);
    	System.out.println("Dog height is: "+height);
    	System.out.println("Dog age is: "+age);
    }
   
    
}
