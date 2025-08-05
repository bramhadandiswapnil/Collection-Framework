package com.example.exception_handling;

public class IllegalStateExceptionexe{
	static void throwIllegalException() {
	       try {
	           throw new IllegalStateException("MyException");
	       }
	       catch (IllegalStateException objA) {
	           System.out.println("Caught: " + objA);
	       }
	   }

	public static void main(String[] args) {
		System.out.println("Calling throwIllegalException from main method:");
		IllegalStateExceptionexe.throwIllegalException();

	}

}
