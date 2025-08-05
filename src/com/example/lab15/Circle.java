package com.example.lab15;

public class Circle extends Shape{
	
	double radius;
	final double PI = 3.14;

	public Circle(double radius) {
		super();
		this.radius = radius;
	}

	@Override
	double getArea() {
		double area = this.PI*radius*radius;
		return area;
	}

	@Override
	void printDetails() {
		System.out.println("Area of Circle = "+getArea());
		
	}

}
