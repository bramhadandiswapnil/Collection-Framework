package com.example.blc;
import java.util.*;

public class CircleMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the radius of circle: ");
		double r = sc.nextDouble();
		double area = Circle.getArea(r);
		System.out.println("The area of circle is: "+area);
		sc.close();

	}

}
