package com.banking.model;

import com.banking.exception.InsufficientBalanceException;

//this is the savings account class
//accepts the account number and customer id

public class SavingsAccount extends Account {

	//there is a withdrawal limit of 25k
	public static final double WLIMIT = 25000;

	//savings account constructor
	public SavingsAccount(long accNumb, long custId) {
		
		//call account's constructor, set type to savings
		super(accNumb, custId, "Savings");
	}

	// method overriding, savings accounts have extra rule before the withdraw
	@Override
	public void withdraw(double amount) throws InsufficientBalanceException {
		
		//check if you are trying to withdraw beyond the limit
		if (amount > WLIMIT) {
			throw new IllegalArgumentException("Savings accounts can only withdraw up to " + WLIMIT + " at a time.");
		}
		//normal withdraw method from account
		super.withdraw(amount); 
	}
}