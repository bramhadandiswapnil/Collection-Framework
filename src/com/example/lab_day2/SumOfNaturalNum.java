/*WAP in java to print the sum of first hundred natural number */
package com.example.lab_day2;

public class SumOfNaturalNum {

	public static void main(String[] args) {
		int s = 0;
		for(int i = 0; i<=100;i++) {
			s+=i;
		}
		System.out.println("Sum of first hundred natural number is: "+s);

	}

}
