package com.example.blc;
import java.util.*;

public class EvenOrOddMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n = sc.nextInt();
		
		if(EvenOrOdd.isEven(n) == true) {
           System.out.println(n+" is Even number.");
	}
		else {
			System.out.println(n+" is Odd number.");
		}
		sc.close();

}
}
