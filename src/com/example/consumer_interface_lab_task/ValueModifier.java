package com.example.consumer_interface_lab_task;

import java.util.Scanner;
import java.util.function.Consumer;

public class ValueModifier {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String: ");
		String name = sc.nextLine();
		System.out.println("Enter an integer: ");
		int n = sc.nextInt();
		
		Consumer<String> stringConsumer = str -> System.out.println(str.toUpperCase());
		stringConsumer.accept(name);
		
		Consumer<Integer> integerConsumer = num -> System.out.println(num*num);
		integerConsumer.accept(n);
		sc.close();

	}

}
