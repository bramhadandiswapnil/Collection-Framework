package com.example.exception_handling;

import java.util.Scanner;

public class SimpleExceptionDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try(sc){
		System.out.println("Enter the first integer (a): ");
		int a = sc.nextInt();
		System.out.println("Enter the first integer (b): ");
		int b = sc.nextInt();
		System.out.println("You entered a = "+a+" and b = "+b);
		}
		catch(Exception e) {
			System.out.println("getMessage():=>\n"+e.getMessage());
			System.out.println("toString():=>\n"+e.toString());
			System.out.println("println():=> InputMismatchException occurred. Please enter only integer numbers.");
			System.out.println("printStackTrace():=> ");
			e.printStackTrace();
		}
//		finally {
//			sc.close();
//		}

	}

}
