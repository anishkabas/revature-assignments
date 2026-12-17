package com.banking;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.model.Customer;
import com.banking.model.Transaction;
import com.banking.operations.BankingOperations;
import com.banking.utility.InputUtility;

import com.banking.exception.CustNotFoundException;
import com.banking.exception.InvalidEmailException;
import com.banking.exception.TransferHasFailedException;

//this is the main method, where you see the menu and handle user input
// if anything fails it shows an error and goes back to the main menu

public class Main {

	public static void main(String[] args) {

		//create new BankOperations bank
		BankOperations bank = new BankingOperations();

		while (true) {
			
			//print the menu

			System.out.println("====================================");
			System.out.println("       BANKING MANAGEMENT SYSTEM");
			System.out.println("====================================");
			System.out.println("1. Create Customer");
			System.out.println("2. Create Bank Account");
			System.out.println("3. View Customer Details");
			System.out.println("4. Deposit Money");
			System.out.println("5. Withdraw Money");
			System.out.println("6. Check Account Balance");
			System.out.println("7. Transfer Money");
			System.out.println("8. View Transaction History");
			System.out.println("9. Exit");

			int choice = InputUtility.readInt("Enter your choice:");

			// if anything goes wrong, show message and go back to the menu
			try {
				switch (choice) {

				case 1: // create customer
					String name = InputUtility.readString("Enter customer name:");
					String email = InputUtility.readString("Enter email:");
					String phone = InputUtility.readString("Enter phone number:");

					long custId = bank.createcust(name, email, phone);
					System.out.println("Customer created. Customer ID: " + custId);
					break;

				case 2: // create bank account
					long cid = InputUtility.readLong("Enter customer ID:");
					String type = InputUtility.readString("Enter account type (Savings or Current):");

					long accNum = bank.createacc(cid, type);
					System.out.println("Account created. Account number: " + accNum);
					break;

				case 3: // view customer details
					long id = InputUtility.readLong("Enter customer ID:");

					Customer c = bank.getcustomerdetails(id); // throws CustNotFoundException if it doesn't exist
					System.out.println(c);
					break;

				case 4: // deposit
					long depAcc = InputUtility.readLong("Enter account number:");
					double depAmt = InputUtility.readDouble("Enter deposit amount:");

					bank.deposit(depAcc, depAmt);
					System.out.println("Deposit successful. New balance: " + bank.getbalance(depAcc));
					break;

				case 5: // withdraw
					long wAcc = InputUtility.readLong("Enter account number:");
					double wAmt = InputUtility.readDouble("Enter withdrawal amount:");

					bank.withdraw(wAcc, wAmt);
					System.out.println("Withdrawal successful. New balance: " + bank.getbalance(wAcc));
					break;

				case 6: // check balance (shows the full account details)
					long bAcc = InputUtility.readLong("Enter account number:");
					System.out.println(bank.getaccdetails(bAcc));
					break;

				case 7: // transfer
					long from = InputUtility.readLong("Enter sender account number:");
					long to = InputUtility.readLong("Enter receiver account number:");
					double tAmt = InputUtility.readDouble("Enter transfer amount:");

					String ref = bank.transfer(from, to, tAmt);
					System.out.println("Transfer successful. Reference: " + ref);
					break;

				case 8: // transaction history
					long hAcc = InputUtility.readLong("Enter account number:");
					List<Transaction> history = bank.gettransactionhistory(hAcc);

					String filter = InputUtility.readString("Filter by DEPOSIT, WITHDRAWAL or TRANSFER (press Enter for all):");
					List<Transaction> shown = bank.filtertransactions(history, filter);

					if (shown.isEmpty()) {
						System.out.println("No transactions found.");
						break;
					}

					// lambda method to print each transaction
					shown.forEach(t -> System.out.println(t));

					// stream to get total amount for each type
					Map<String, Double> summary = bank.gettransactionsummary(shown);
					System.out.println("----- Summary -----");
					summary.forEach((t, total) -> System.out.println(t + ": " + total));
					break;

				case 9: // exit
					System.out.println("Goodbye!");
					return;

				default:
					//if your input in invalid
					System.out.println("Invalid choice, please enter a number from 1 to 9.");
				}

				//if any sort of error happens, like with the database
				//print a message and go back to the menu
				
			} catch (InvalidAccountException | InsufficientBalanceException | CustNotFoundException
					| InvalidEmailException | TransferHasFailedException e) {
				System.out.println("Error: " + e.getMessage());
			} catch (IllegalArgumentException e) {
				System.out.println("Error: " + e.getMessage());
			} catch (SQLException e) {
				System.out.println("Database error: " + e.getMessage());
			}
		}
	}
}