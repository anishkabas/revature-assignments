package com.banking.model;

public class CurrentAccount extends Account {
	
	//the current account class
	//inherits the withdraw method from account

    public CurrentAccount(long accNumb, long custId) {
    	//use super to get account constructor
        super(accNumb, custId, "Current");
        
    }
}
