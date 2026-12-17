package com.banking.exception;

//exception thrown when the balance is insufficient for a withdrawal/transfe

public class InsufficientBalanceException extends Exception {
	
	//create exception with message
    public InsufficientBalanceException(String message) {
        super(message);
    }
}