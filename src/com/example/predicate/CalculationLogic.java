package com.example.predicate;

import java.util.Scanner;
import java.util.function.Predicate;

public class CalculationLogic {
	
	public static boolean testPredicate(Predicate<Integer> p, int n) {
		return p.test(n);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n = sc.nextInt();
		Predicate<Integer> isEven = num -> num%2 == 0;
		Predicate<Integer> isGreaterThanTen = num -> num>10;
		Predicate<Integer> isPrime = num ->{
			int c = 0;
			for(int i = 1; i<= num;i++) {
				if(num%i==0) {
					c++;
				}
			}
			
			if(c==2) {
				return true;
			}
			return false;
		};
		boolean b = testPredicate(isEven, n);
		boolean b1 = testPredicate(isGreaterThanTen, n);
		boolean b2 =  testPredicate(isPrime, n);
		
		System.out.println(n+" is even: "+b);
		System.out.println(n+" is greater than 10: "+b1);
		System.out.println(n+" is  prime: "+b2);
		sc.close();

	}

}
