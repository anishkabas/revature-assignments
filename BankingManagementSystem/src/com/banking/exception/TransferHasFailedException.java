package com.banking.exception;

// thrown when a transfer could not be saved, all changes need to be rolled back

public class TransferHasFailedException extends Exception {

	//constructor to create exception with message
    public TransferHasFailedException(String message) {
        super(message);
    }

    // constructor with cause so it is not lost
    public TransferHasFailedException(String message, Throwable cause) {
        super(message, cause);
    }
}