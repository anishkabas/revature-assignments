package com.banking.operations;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.banking.BankOperations;
import com.banking.database.DBConnection;
import com.banking.exception.CustNotFoundException;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.exception.InvalidEmailException;
import com.banking.exception.TransferHasFailedException;
import com.banking.model.Account;
import com.banking.model.CurrentAccount;
import com.banking.model.Customer;
import com.banking.model.SavingsAccount;
import com.banking.model.Transaction;
import com.banking.utility.AccountNumberGenerator;


public class BankingOperations implements BankOperations {

	//logger log to write messages to logs/banking.log
	private static final Logger log = LoggerFactory.getLogger(BankingOperations.class);





	// create a new customer, returns the new customer id
	@Override
	public long createcust(String name, String email, String phone) throws InvalidEmailException, SQLException {

		// validate input of name, email, phone before looking at the database

		//name can't be empty, longer than 100 chars, or outside this regex
		if (name.isEmpty()) {
			throw new IllegalArgumentException("Name is required.");
		}
		if (name.length() > 100) {
			throw new IllegalArgumentException("Name can be at most 100 characters.");
		}

		if (!name.matches("[A-Za-z][A-Za-z .'-]*")) {
			throw new IllegalArgumentException("Name can only contain letters, spaces, apostrophes, dots and hyphens.");
		}

		// the email can't be empty, longer than 100, or outside this regez
		if (email.isEmpty()) {
			throw new InvalidEmailException("Email is required.");
		}

		if (email.length() > 100) {
			throw new InvalidEmailException("Email can be at most 100 characters.");
		}

		if (!email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
			
			throw new InvalidEmailException("'" + email + "' is not a valid email. Use a format like name@example.com");
		
		}

		// the phone number can't be empty or the wrong digits, or not unique
		if (phone.isEmpty()) {
			
			throw new IllegalArgumentException("Phone number is required.");
		}
		if (!phone.matches("[0-9]{10,15}")) {
			
			throw new IllegalArgumentException("Phone number must be 10 to 15 digits with no spaces or dashes, e.g. 3015551234");
		
		}

		if (getcustomerdetails(email) != null) {
			
			throw new InvalidEmailException("The email " + email + " is already registered.");
		}

		// the sql command to add a new customer (each ? is filled in later)
		String sql = "INSERT INTO customers (customer_name, email, phone) VALUES (?, ?, ?)";

		// open a connection; try-with-resources closes it at the end
		try (Connection con = DBConnection.getConn(); PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

			//fill in ? marks with the customer details
			ps.setString(1, name);
			ps.setString(2, email);
			ps.setString(3, phone);
			ps.executeUpdate();

			// mysql creates the customer id for us, so we read it back
			ResultSet k = ps.getGeneratedKeys();
			k.next();
			long newId = k.getLong(1);

			//log that customer has been created
			log.info("Customer has been created, ID = " + newId);

			return newId;


		}
	}

	// finds a customer by customer id
	@Override
	public Customer getcustomerdetails(long custid) throws CustNotFoundException, SQLException {


		//id must be a positive number
		checkId(custid, "Customer ID");

		//sql to find one customer by id
		String sql = "SELECT * FROM customers WHERE customer_id = ?";

		try (Connection con = DBConnection.getConn(); PreparedStatement ps = con.prepareStatement(sql)) {

			//fill in ? with customer details
			ps.setLong(1, custid);
			ResultSet r = ps.executeQuery();

			// if a row was found, turn it into a customer
			if (r.next()) {
				return new Customer(r.getLong("customer_id"), r.getString("customer_name"), r.getString("email"), r.getString("phone"));
			}

			// no row found = customer doesn't exist
			throw new CustNotFoundException("Customer " + custid + " does not exist.");
		}
	}

	// method overloading: same name, but searches by email instead of id
	@Override
	public Customer getcustomerdetails(String email) throws SQLException {



		//the sql command
		String sql = "SELECT * FROM customers WHERE email = ?";

		try (Connection con = DBConnection.getConn(); PreparedStatement ps = con.prepareStatement(sql)) {

			// fill in the ? with email, run the search
			ps.setString(1, email);
			ResultSet r = ps.executeQuery();

			// if a row was found, turn it into customer object
			if (r.next()) {
				return new Customer(r.getLong("customer_id"), r.getString("customer_name"),
						r.getString("email"), r.getString("phone"));
			}

			// no customer found (used to check if an email is already taken)
			return null;
		}
	}

	
	
	
	//createacc opens account for an existing customer and returns the new account number
	@Override
	public long createacc(long custid, String acctype) throws CustNotFoundException, SQLException {
		
		// the type must be savings or current
		
		if (!acctype.equalsIgnoreCase("Savings") && !acctype.equalsIgnoreCase("Current")) {
			throw new IllegalArgumentException("'" + acctype + "' is not a valid account type. Enter Savings or Current.");
		}



		//customer must exist (throws exception if not)
		
		getcustomerdetails(custid);

		//keep generating nums until I find one that isn't used yet
		
		long accnum = AccountNumberGenerator.generate();
		boolean taken = true;
		while (taken) {
			try {
				// if this loads, the number is already used
				getaccdetails(accnum);
				accnum = AccountNumberGenerator.generate();
			} catch (InvalidAccountException e) {
				taken = false;
			}
		}

		// polymorphism - account variable can be a savings or a currentaccount
		
		Account acc;
		
		if (acctype.equals("Savings")) {
			
			acc = new SavingsAccount(accnum, custid);
			
		} else if (acctype.equals("Current")) {
			
			acc = new CurrentAccount(accnum, custid);
			
		} else {
			
			throw new IllegalArgumentException("Account type must be Savings or Current");
		}

		// the sql command to add a new account
		String sql = "INSERT INTO accounts (account_number, customer_id, account_type, balance, created_date) VALUES (?, ?, ?, ?, ?)";

		try (Connection con = DBConnection.getConn(); PreparedStatement ps = con.prepareStatement(sql)) {

			// fill in the ? with the details
			ps.setLong(1, acc.getAccNumb());
			ps.setLong(2, acc.getCustId());
			ps.setString(3, acc.getAccType());
			ps.setDouble(4, acc.getBalance());
			ps.setDate(5, Date.valueOf(acc.getCDate()));

			// run the insert
			ps.executeUpdate();
		}

		//logging
		log.info("Account " + accnum + " created for customer " + custid);
		return accnum;
	}

	// finds an account by account number
	@Override
	public Account getaccdetails(long accnum) throws InvalidAccountException, SQLException {
		
		
		// the account number must be a positive number
		checkId(accnum, "Account number");

		//sql command to find one account by number
		String sql = "SELECT * FROM accounts WHERE account_number = ?";

		try (Connection con = DBConnection.getConn(); PreparedStatement ps = con.prepareStatement(sql)) {

			//fill in ?
			ps.setLong(1, accnum);
			ResultSet r = ps.executeQuery();

			// no row found = account doesn't exist
			if (!r.next()) {
				throw new InvalidAccountException("Account " + accnum + " does not exist.");
			}

			//build the right kind of account so withdraw() rules are used
			
			Account acc;
			if (r.getString("account_type").equals("Savings")) {
				
				acc = new SavingsAccount(accnum, r.getLong("customer_id"));
				
			} else {
				
				acc = new CurrentAccount(accnum, r.getLong("customer_id"));
				
			}

			// copy saved balance, creation date into the object
			acc.setBalance(r.getDouble("balance"));
			acc.setCDate(r.getDate("created_date").toLocalDate());
			return acc;
		}
	}

	// returns current balance of an account
	@Override
	public double getbalance(long accnum) throws InvalidAccountException, SQLException {
		return getaccdetails(accnum).getBalance();
	}

	
	//adds money to an account, records deposit
	@Override
	public void deposit(long accnumb, double amount) throws InvalidAccountException, SQLException {

		// check amount first
		checkAmount(amount);

		
		// load the account, throws exceptio if it doesn't exist
		Account acc = getaccdetails(accnumb);

		
		// checks amount>0, adds it to the balance
		acc.deposit(amount);

		
		try (Connection con = DBConnection.getConn()) {
			
			//save new balance
			updateBalance(con, accnumb, acc.getBalance());

			// record deposit in the transactions table
			addTransaction(con, accnumb, "DEPOSIT", amount, null);

			// write a line to the log file
			log.info("Deposit " + amount + " to account " + accnumb);
		}
	}

	// takes money out of an account and records the withdrawal
	@Override
	public void withdraw(long accnumb, double amount) throws InvalidAccountException, InsufficientBalanceException, SQLException {

		//check the amount before
		checkAmount(amount);

		//load the account, throw exception if it doesn't exist
		Account acc = getaccdetails(accnumb);

		//checks amount>0, enough balance, and savings limit
		acc.withdraw(amount);

		try (Connection con = DBConnection.getConn()) {
			// save the new balance
			updateBalance(con, accnumb, acc.getBalance());

			//record withdrawal in the transactions table
			addTransaction(con, accnumb, "WITHDRAWAL", amount, null);

			//logging
			log.info("Withdraw " + amount + " from account " + accnumb);
		}
	}

	// moves money between two accounts and returns the reference number for the transfer
	@Override
	public String transfer(long accfrom, long accto, double amount) throws InvalidAccountException, InsufficientBalanceException, TransferHasFailedException, SQLException {

		//can't send money to the same account
		if (accfrom == accto) {
			throw new IllegalArgumentException("Sender/receiver must be different");
		}

		// check the amount before touching the database
		checkAmount(amount);

		//both accounts must exist (getaccdetails throws if not)
		Account sender = getaccdetails(accfrom);
		Account receiver = getaccdetails(accto);

		// these check the amount and the balance before anything is saved
		sender.withdraw(amount);
		receiver.deposit(amount);

		//one reference number shared by both transaction rows
		String ref = "TRF" + System.currentTimeMillis();

		//everything below is saved together, or not at all
		Connection con = DBConnection.getConn();
		try {
			// don't save anything until commit()
			con.setAutoCommit(false);

			// update both balances
			updateBalance(con, accfrom, sender.getBalance());
			updateBalance(con, accto, receiver.getBalance());

			// record transfer on both accounts
			addTransaction(con, accfrom, "TRANSFER_OUT", amount, ref);
			addTransaction(con, accto, "TRANSFER_IN", amount, ref);

			// save all 4 changes
			con.commit();

			// write a line to the log file
			log.info("Transferred " + amount + " from " + accfrom + " to " + accto);
			return ref;

		} catch (SQLException e) {
			//log
			log.error("Transferring " + accfrom + " to " + accto + " failed " + e.getMessage());

			//undo all 4 changes, mainain the atomicity
			con.rollback();

			// tell the user the transfer failed, no money was moved
			throw new TransferHasFailedException("Transfer " + accfrom + " to " + accto
					+ " failed, " + e.getMessage(), e);
		} finally {
			con.close();
		}
	}





	// returns all transactions for an account, newest first
	@Override
	public List<Transaction> gettransactionhistory(long accnum) throws InvalidAccountException, SQLException {

		// make sure account exists
		getaccdetails(accnum);

		//sql to get every transaction for one account new first
		String sql = "SELECT * FROM transactions WHERE account_number = ? ORDER BY transaction_date DESC";

		//an empty list to collect the transactions in
		List<Transaction> list = new ArrayList<>();

		try (Connection con = DBConnection.getConn();
				PreparedStatement ps = con.prepareStatement(sql)) {

			// fill in ? with account number and run search
			ps.setLong(1, accnum);
			ResultSet r = ps.executeQuery();

			// go through each row and turn it into a transaction object
			while (r.next()) {
				Transaction t = new Transaction(r.getLong("account_number"), r.getString("transaction_type"), r.getDouble("amount"), r.getString("transaction_reference"));
				t.setId(r.getInt("transaction_id"));
				t.setDateTime(r.getTimestamp("transaction_date").toLocalDateTime());

				// add it to the list
				list.add(t);
			}
		}
		return list;
	}

	// lambda + stream - keep only the transactions of one type
	@Override
	public List<Transaction> filtertransactions(List<Transaction> transactions, String type) {
		// no filter typed, so keep everything
		if (type.isEmpty()) {
			return transactions;
		}

		return transactions.stream()
				.filter(t -> t.getType().startsWith(type.toUpperCase()))
				.collect(Collectors.toList());
	}




	// stream: add up the amounts for each transaction type
	@Override
	public Map<String, Double> gettransactionsummary(List<Transaction> transactions) {
		// group the transactions by type, add up the amounts in each group
		return transactions.stream()
				.collect(Collectors.groupingBy(Transaction::getType,
						Collectors.summingDouble(Transaction::getAmount)));
	}




	// customer ids and account numbers must be positive
	private void checkId(long id, String what) {
		// zero or negative numbers are never valid ids
		if (id <= 0) {
			throw new IllegalArgumentException(what + " must be a positive number.");
		}
	}

	// money: a real number, more than 0, at most 2 decimal places
	private void checkAmount(double amount) {
		// "NaN" and "Infinity" are not real amounts
		if (Double.isNaN(amount) || Double.isInfinite(amount)) {
			throw new IllegalArgumentException("Please enter a real amount, for example 250 or 99.50");
		}
		// the amount must be more than zero
		if (amount <= 0) {
			throw new IllegalArgumentException("Amount must be greater than zero.");
		}
		//if this changes the amount, it had more than 2 decimals
		if (Math.round(amount * 100) / 100.0 != amount) {
			throw new IllegalArgumentException("Amount can have at most 2 decimal places, e.g. 99.50");
		}
		//biggest amount the database column can hold
		if (amount > 9999999999.99) {
			throw new IllegalArgumentException("Amount is too large. The maximum is 9,999,999,999.99");
		}
	}




	// saves the new balance of an account
	private void updateBalance(Connection con, long accnum, double newBalance) throws SQLException {
		//sql command to change one account's balance
		String sql = "UPDATE accounts SET balance = ? WHERE account_number = ?";

		try (PreparedStatement ps = con.prepareStatement(sql)) {
			// fill in new balance and account number, then run it
			ps.setDouble(1, newBalance);
			ps.setLong(2, accnum);
			ps.executeUpdate();
		}
	}

	// saves one row in the transactions table
	private void addTransaction(Connection con, long accnum, String type, double amount, String ref) throws SQLException {
		//sql command to add one transaction record
		String sql = "INSERT INTO transactions (account_number, transaction_type, amount, transaction_reference, transaction_date) VALUES (?, ?, ?, ?, ?)";

		try (PreparedStatement ps = con.prepareStatement(sql)) {
			// fill in the transaction's details
			ps.setLong(1, accnum);
			ps.setString(2, type);
			ps.setDouble(3, amount);
			// null for deposits and withdrawals
			ps.setString(4, ref);
			// the current date and time (java 8 date-time api)
			ps.setTimestamp(5, Timestamp.valueOf(LocalDateTime.now()));

			// run the insert
			ps.executeUpdate();
		}
	}
}