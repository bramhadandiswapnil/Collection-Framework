package com.example.lab15;

public class Triangle extends Shape{

	double base;
	double height;
	public Triangle(double base, double height) {
		super();
		this.base = base;
		this.height = height;
	}

	@Override
	double getArea() {
		double area = 0.5 * base * height;
		return area;
	}

	@Override
	void printDetails() {
		System.out.println("Area of triangle is = "+getArea());
		
	}
	

}
