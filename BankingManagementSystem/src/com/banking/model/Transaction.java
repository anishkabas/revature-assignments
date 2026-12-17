package com.banking.model;



import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

//the transaction class
//one record of a deposit, a withdrawal, or one half of a transfer

public class Transaction {

    //date/time format of the transaction when printing e.g 2026-12-17 14:05:12
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    //transaction instance variables
    private int id;
    private long accNumb;

    //deposit or transfer out or in or withdrawal
    private String type;

    private double amount;

    // reference number shared by both sides of a transfer (null if not transfer)
    private String ref;

    private LocalDateTime date;

    // the other side of a transfer
    private long otherAccount;

    // new transaction constructor
    public Transaction(long accNumb, String type, double amount, String ref) {
    	
        this.accNumb = accNumb;
        this.type = type;
        this.amount = amount;
        
        this.ref = ref;
        this.date = LocalDateTime.now();
    }


    //getter methods for id, acc number, type, amount, reference number, date and time
    public int getId() {

    	return id;
    }

    public long getAccountNumber() { 
    	
    	return accNumb; 
    }
    
    public String getType() { 
    	
    	return type; 
    }
    
    public double getAmount() { 
    	
    	return amount; 
    	}
    
    
    public String getRef() { 
    	
    	return ref; 
    	
    	}
    
    public LocalDateTime getDateTime() { 
    	
    	return date; 
    	
    	}

    // setter for id
    public void setId(int id) {

    	this.id = id;
    }

    // setter for the real date/time from the database
    public void setDateTime(LocalDateTime date) {

    	this.date = date;
    }

    //returns account on the other side of a transfer
    public long getOtherAccount() {

    	return otherAccount;
    }

    //setter for account on the other side of a transfer
    public void setOtherAccount(long otherAccount) {

    	this.otherAccount = otherAccount;
    }

    //toString method
    @Override
    public String toString() {

    	String dateText = date.format(FORMAT);
    	String typeText = String.format("%-12s", type);
    	String amountText = String.format("%12.2f", amount);

    	// deposits and withdrawals have no reference, so show "-"
    	String refText = "-";
    	if (ref != null) {
    		refText = ref;
    	}

    	// put all the parts together, separated by " | "
    	String text = dateText + " | " + typeText + " | " + amountText + " | Ref: " + refText;

    	// only add the other account for transfers
    	if (otherAccount != 0) {
    		text = text + " | Other account: " + otherAccount;
    	}

    	return text;
    }
}