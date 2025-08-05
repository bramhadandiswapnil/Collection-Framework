package com.example.lab15;

public class Testing {

	public static void main(String[] args) {
		Shape rectangle = new Rectangle(30.3,45.4);
		rectangle.printDetails();
		
		Shape circle = new Circle(23.2);
		circle.printDetails();
		
		Shape triangle = new Triangle(146.2,40.0);
		triangle.printDetails();

	}

}

