package com.example.elc;
import java.util.*;
import com.example.blc.*;

public class RoundedSumMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter three numbers: ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		
		int sum = RoundedSum.sumOfRoundedValues(a, b, c);
		System.out.println("Sum of Rounded numbers of "+a+" "+b+" "+c+" is: "+sum);
		sc.close();

	}

}
