package com.banking.model;


//class to create a new customer
//accept the customer's name, email, phone number
//generate a customer id


public class Customer {

	//customer instance variables
    private long custId;
    private String name;
    private String email;
    private String phone;

    //customer constructor
    public Customer(long custId, String name, String email, String phone) {
    	
    	
        this.custId = custId;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    //getters to return customer id, name, email, phone
    public long getCustId() { 
    	
    	return custId; 
    	
    	}
    
    public String getName() { 
    	
    	return name; 
    	}
    
    public String getEmail() { 
    	
    	return email; 
    	}
    
    public String getPhone() { 
    	
    	return phone; 
    	
    	}

    //toString method to print customer details
    @Override
    public String toString() {
        return "Customer ID: " + custId + ", Name: " + name
             + ", Email: " + email + ", Phone: " + phone;
    }
}