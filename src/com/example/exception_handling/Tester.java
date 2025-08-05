package com.example.exception_handling;

import java.util.Scanner;

class ParentClass {
	
	public void loadingClass(String s) throws ClassNotFoundException
	{
		Class.forName(s);
	}
}
class ChildClass extends ParentClass{

	@Override
	public void loadingClass(String s) throws IllegalArgumentException 
			{
		
		if(s.isEmpty()) {
			throw new IllegalArgumentException();
		}
		
		try {
			super.loadingClass(s);
			System.out.println("Class Loaded Successfully..");
		}
		
		catch(ClassNotFoundException e) {
			System.out.println("Error loading class in ChildClass. Converting to unchecked exception.\nException caught: Unchecked Exception: RuntimeException from ChildClass");
		}
	}	
}

public class Tester{
	public static void main(String[]args) {
		
		ChildClass c = new ChildClass();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter fully qualified class name: ");
		String name = sc.nextLine();
		
		try {
			c.loadingClass(name);
		} catch (IllegalArgumentException e) {
			System.out.println("Exception caught: Class name cannot be empty");
		}
		sc.close();
		
		
	}
}