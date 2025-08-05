package com.example.collection;

import java.util.ArrayList;
import java.util.Collections;

public class ProductMain {

	public static void main(String[] args) {
		ArrayList<Product> p = new ArrayList<Product>();
		p.add(new Product(1,"Mobile",22000D));
		p.add(new Product(2,"Camera",30000D));
		p.add(new Product(3,"Laptop",52000D));
		p.add(new Product(4,"Watch",10000D));
		
		System.out.println("Object before sorting..");
		p.forEach(System.out::println);
		Collections.sort(p);
		
		System.out.println("Object after sorting..");
		p.forEach(System.out::println);
		
	}

}
