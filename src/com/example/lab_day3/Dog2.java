package com.example.lab_day3;

public class Dog2 {
    String name;
    double height;
    int age;
    
    public void getDogInformation(String n,double h,int a) {
    	name = n;
    	height = h;
    	age = a;
    	
    	System.out.println("Dog name is: "+name);
    	System.out.println("Dog height is: "+height);
    	System.out.println("Dog age is: "+age);
    	
    }
}
