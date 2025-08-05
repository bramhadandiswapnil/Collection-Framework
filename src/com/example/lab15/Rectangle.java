package com.example.lab15;

public class Rectangle extends Shape{
	
	double length;
	double breadth;

	public Rectangle(double length, double breadth) {
		super();
		this.length = length;
		this.breadth = breadth;
	}

	@Override
	double getArea() {
		double area = this.length * this.breadth;
		return area;
	}

	@Override
	void printDetails() {
		System.out.println("Area of rectangle = "+getArea());
		
	}

}
