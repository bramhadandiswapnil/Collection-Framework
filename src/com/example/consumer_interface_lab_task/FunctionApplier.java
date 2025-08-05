package com.example.consumer_interface_lab_task;

import java.util.Scanner;
import java.util.function.Function;

public class FunctionApplier {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String: ");
		String string = sc.nextLine();
		System.out.print("Enter a integer: ");
		int n = sc.nextInt();
		
		Function<String,Integer> getStringLength = str -> str.length();
		System.out.println("String length of \""+string+"\":"+getStringLength.apply(string));
		
		Function<Integer,Double> testInteger = num -> num/2.0;
		System.out.println("Result of dividing "+n+" by 2: "+testInteger.apply(n));
		sc.close();

	}

}
