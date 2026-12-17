package com.banking;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.banking.exception.CustNotFoundException;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.exception.InvalidEmailException;
import com.banking.exception.TransferHasFailedException;
import com.banking.model.Account;
import com.banking.model.Customer;
import com.banking.model.Transaction;

public interface BankOperations {
	
	// create new customer, return new customer id
	public long createcust(String name, String email, String phone) throws InvalidEmailException, SQLException;
	
	// Opens a savings/current account for existing customer and return the new acct number
	public long createacc(long custid, String acctype) throws CustNotFoundException, SQLException;
	
	
	//find customer based on their customer id
	public Customer getcustomerdetails(long custid) throws CustNotFoundException, SQLException;
	
	//find customer by their email (not id)
	public Customer getcustomerdetails(String email) throws SQLException;
	
	//find account by its account id
	public Account getaccdetails(long accnum) throws InvalidAccountException, SQLException;
	
	
	//deposit money in an account
	public void deposit(long accnumb, double amount) throws InvalidAccountException, SQLException;
	
	//withdraw money from the account
	public void withdraw(long accnumb, double amount) throws InvalidAccountException, InsufficientBalanceException, SQLException;
	
	
	//transfer money between 2 accounts and return its reference numbe
	public String transfer(long accfrom, long accto, double amount) throws InvalidAccountException, InsufficientBalanceException, TransferHasFailedException, SQLException;
	
	
	// gets the balance for an account
	public double getbalance(long accnum) throws InvalidAccountException, SQLException;

	
	//get the full transaction history for an account starting with newest
	public List<Transaction> gettransactionhistory(long accnum) throws InvalidAccountException, SQLException;
	
	// filters transaction of each type e.g deposit, withdrawal, transfer
	public List<Transaction> filtertransactions(List<Transaction> transactions, String type);
	
	// adds up total amount for each transaction type.
	public Map<String, Double> gettransactionsummary(List<Transaction> transactions);

}