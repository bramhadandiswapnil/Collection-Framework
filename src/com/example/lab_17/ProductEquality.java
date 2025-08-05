package com.example.lab_17;

public class ProductEquality {

	public static void main(String[] args) {
		Product p1 = new Product(111,"Laptop");
		Product p2 = new Product(111,"Laptop");
		System.out.println(p1.equals(p2));
		

	}

}
