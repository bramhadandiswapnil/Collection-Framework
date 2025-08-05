package com.example.predicate;

import java.util.Scanner;
import java.util.function.Consumer;

public class ValueModifier {
	
	public static void modifyValue(int value, Consumer<Integer> c) {
		c.accept(value);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n = sc.nextInt();
		Consumer<Integer> doubleValue = num -> System.out.println("After doubling the value: "+(num+num));
		Consumer<Integer> incrementBy= num -> System.out.println("After incrementing the value by 3: "+(num+3));
		Consumer<Integer> squareValue= num -> System.out.println("After squaring the value: "+num*num);
		
		modifyValue(n,doubleValue);
		modifyValue(n,incrementBy);
		if(n > 0) {
		modifyValue(n,squareValue);
		}
		sc.close();
		
	}

}
