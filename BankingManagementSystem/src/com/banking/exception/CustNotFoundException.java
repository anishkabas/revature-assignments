package com.banking.exception;

// thrown when a customer id is not found in the database
public class CustNotFoundException extends Exception {
	
	//creates exception with message
    public CustNotFoundException(String message) {
        super(message);
    }
}