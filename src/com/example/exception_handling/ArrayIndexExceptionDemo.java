package com.example.exception_handling;

import java.util.Scanner;

public class ArrayIndexExceptionDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		try {
	       int a[] = new int[2];
		   a[0] = 10;
		   a[1] = 20;
		   System.out.println("Enter the index position: ");
		   int i = sc.nextInt();
		   System.out.println(a[i]);
		}
		catch(Exception e) {
			System.out.println("getMessage():=>\n"+e.getMessage());
			System.out.println("toString():=>\n"+e.toString());
			System.out.println("println():=> You tried to access an invalid array index. Please check the index range.");
			System.out.println("printStackTrace():=> ");
			e.printStackTrace();
		}
		finally {
			sc.close();
		}

	}

}
