package com.example.exception_handling;

@SuppressWarnings("serial")
public class InsufficientFundsException extends Exception{

	public InsufficientFundsException(String message) {
		super(message);
	}
	
}

@SuppressWarnings("serial")
class InvalidAmountException extends RuntimeException{

	public InvalidAmountException(String message) {
		super(message);
	}
	
}

@SuppressWarnings("serial")
class AccountNotFoundException extends RuntimeException{

	public AccountNotFoundException(String message) {
		super(message);
	}
	
	
}

@SuppressWarnings("serial")
class LoanNotAllowedException extends RuntimeException{

	public LoanNotAllowedException(String message) {
		super(message);
	}
	
}

