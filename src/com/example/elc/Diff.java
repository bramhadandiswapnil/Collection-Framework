package com.example.elc;
import java.util.*;

import com.example.blc.TwoDigitsDifference;
public class Diff {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter two digit number: ");
		int n = sc.nextInt();
		int diff = TwoDigitsDifference.getDiffOfDigits(n);
		System.out.println("The Difference between digits is: "+diff);
		sc.close();
	}

}
