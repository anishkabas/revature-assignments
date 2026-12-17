
package com.banking.model;

import java.time.LocalDate;

import com.banking.exception.InsufficientBalanceException;

//this is the account class
//accept the account number, customer's id, and account type
//generate an account number
//type can be savings or current

public class Account {

	
	//account instance variables
    private long accNumb;
    private long custId;
    private String accType;
    
    private double balance;
    private LocalDate CDate;

    
    //account constructor with account number, id, account type
    public Account(long accNumb, long custId, String accType) {
    	
        this.accNumb = accNumb;
        
        this.custId = custId;
        this.accType = accType;
        
        this.balance = 0.0;
        this.CDate = LocalDate.now();
        
    }

    //getter method to return the account number, custtomer id, account type, balance
    public long getAccNumb() { 
    	
    	return accNumb; 
    	
    	}
    
    public long getCustId() { 
    	
    	
    	return custId; 
    	}
    
    public String getAccType() { 
    	
    	return accType; 
    	}
    
    
    public double getBalance() { 
    	return balance; 
    	
    	}
    
    //returns date account was created
    public LocalDate getCDate() { 
    	
    	return CDate; 
    	}
    
    
    //setter to set balance 
    public void setBalance(double balance) {

    	this.balance = balance;
    }

    //set the creation date
    public void setCDate(LocalDate CDate) {

    	this.CDate = CDate;
    }

    //deposits the amount, adds it to balance

    public void deposit(double amount) {
    	
    	if (amount <= 0) {
    		throw new IllegalArgumentException("Deposit amount must be greater than zero.");
    	}
        balance = balance + amount;
        
    }

    //withdraw money from the account
    public void withdraw(double amount) throws InsufficientBalanceException {
    	
    	if (amount <= 0) {
    		throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
    	}
        if (amount > balance) {
        	
            throw new InsufficientBalanceException("There is not enough balance");
        }
        
        
        balance = balance - amount;
    }

    //toString method
    @Override
    public String toString() {
        return "Account No: " + accNumb + ", Customer ID: " + custId + ", Type: " + accType
             + ", Balance: " + String.format("%.2f", balance) + ", Created: " + CDate;
    }
}