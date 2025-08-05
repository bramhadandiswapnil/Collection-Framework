package com.example.consumer_interface_lab_task;

import java.util.function.Supplier;

public class RandomValueGenerator {

	public static void main(String[] args) {
		Supplier<String> stringSupplier = () -> "NIT"+(int)(Math.random()*10000);
		System.out.println(stringSupplier.get());
		
		Supplier<Integer> integerSupplier = () -> (int)(Math.random()*100);
		System.out.println(integerSupplier.get());	
	}

}
