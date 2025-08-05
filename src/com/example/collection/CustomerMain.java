package com.example.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class CustomerMain {

	public static void main(String[] args) {
		ArrayList<Customer> c = new ArrayList<Customer>();
		c.add(new Customer(1,"Danayya Swami",12000D));
		c.add(new Customer(2,"Piyush",22000D));
		c.add(new Customer(3,"Nilesh Kumar",32000D));
		
		System.out.println("Object before sorting...");
		c.forEach(System.out::println);
		
		System.out.println("Object after sorting by id");
		Comparator<Customer> cid = (c1,c2)->c1.getCustomerName().compareTo(c2.getCustomerName());
		
		Collections.sort(c, cid);
		c.forEach(System.out::println);
		

	}

}
