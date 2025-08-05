package com.example.exception_handling;

public class ArrayStoreExample {
	
	public static void storeObjects() throws ArrayStoreException {
	
			Object strings[] = new String[5];
			  strings[0] = "Hello";   
		      strings[1] = "World";   
		      strings[2] = 123; 
		      System.out.println("Objects stored successfully.");		
	}

	public static void main(String[] args) {	
		try {
			storeObjects();
		}
		catch(ArrayStoreException e) {
			System.out.println("ArrayStoreException caught: Incompatible type: java.lang.Integer cannot be stored in an array of java.lang.String");
		}

	}

}
