package com.example.object_class_methods;

public class ProductEquality {

	public static void main(String[] args) {
		Product p = new Product(1,"Mobile");
		Product p1 = new Product(1,"Mobile");
		
		System.out.println(p.equals(p1));
	}

}
