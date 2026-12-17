package com.banking.exception;

//the invalid account exception class
//for when an account number doesn't actually exist in the database

public class InvalidAccountException extends Exception {
	
	//creates new exception with message
    public InvalidAccountException(String message) {
        super(message);
    }
}