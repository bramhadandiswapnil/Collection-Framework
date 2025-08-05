/*WAP in java to print table of the given number (Number must be taken from  Scanner class)*/
package com.example.lab_day2;
import java.util.*;

public class MulTable {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n = sc.nextInt();
		
		for(int i = 1;i <= 10;i++) {
			System.out.println(n+" * "+i+" = "+n*i);
		}
		sc.close();
	}

}
