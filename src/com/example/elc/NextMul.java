package com.example.elc;

import java.util.*;
import com.example.blc.*;

public class NextMul {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n = sc.nextInt();
		
		int nextmul = NextMultipleOfHundred.getNextMultipleOfHundred(n);
		
		System.out.println("Next multiple of hundred of "+n+" is: "+nextmul);
		sc.close();

	}

}
