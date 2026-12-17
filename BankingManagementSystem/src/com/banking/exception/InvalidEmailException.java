package com.banking.exception;

// thrown when an email is empty or invalid or already exists

public class InvalidEmailException extends Exception {
	
	//creates exception with message
    public InvalidEmailException(String message) {
        super(message);
    }
}