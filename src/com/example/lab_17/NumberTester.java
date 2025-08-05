package com.example.lab_17;

import java.util.Scanner;
import java.util.function.Predicate;

public class NumberTester {

	public static void main(String[] args) {
		Predicate<Integer> isEven = num -> num%2==0;
		Predicate<Integer> isPrime = num -> {
			int count =0;
			for(int i = 1; i<=num;i++) {
				if(num%i == 0) {
					count++;
				}
			}
			if(count == 2) {
				return true;
			}
			return false;
		};
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number:");
		int num = sc.nextInt();
		System.out.println("Is "+num+" even?"+isEven.test(num));
		System.out.println("Is "+num+" prime?"+isPrime.test(num));
		sc.close();
	}

}
