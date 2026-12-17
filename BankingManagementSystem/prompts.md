Test class: AccountTest.java

What it tests: Account.java, CurrentAccount.java, SavingsAccount.java

Prompt:

You are a Java developer that is writing JUnit 5 tests for a banking management system app. You will write tests on the Account class, which has the methods has deposit() and withdraw(). Both should reject amounts that are zero or negative, and withdraw() should throw InsufficientBalanceException when there isn't enough money. SavingsAccount can't withdraw more than 25,000 at a time, but CurrentAccount has no limit. Make a test class called AccountTest in the package com.banking.tests that checks a new account starts at 0, that good and bad deposits and withdrawals work correctly, that withdrawing too much fails, and the savings limit works. Keep tests simple and easy to read, one check per test, clear test names and short comments.

-----------------------------------------------

Test class: CustomerTest.java

What it tests: Customer.java

Prompt:

You are a Java developer that's writing JUnit 5 tests for a simple Java banking management . You will work with the Customer class that stores a customer ID, name, email and phone number, has a getter for each one, and has a toString() that prints everything. Make a test class called CustomerTest in the package com.banking.tests that checks each getter returns the right value, that toString() shows the correct text, and that two different customers keep their own details. Keep the tests simple and easy to read, with one check per test, clear test names and short comments.

----------------------------------------------------------

Test class: BankingOpsTest.java

What it tests: BankingOperations.java

Prompt:

You are a Java developer writing JUnit 5 tests for a simple Java 17 banking management system app. Write tests on the BankingOperations class which has two methods use streams: filtertransactions() keeps only one type of transaction (like DEPOSIT or TRANSFER), and gettransactionsummary() adds up the total amount for each type. Write a test class called BankingOpsTest that tests only these two methods, using a small list of made-up transactions. Check that filtering by each type works, that an empty filter returns everything, the totals are correct, and that an empty list works. Keep the tests simple and easy to read, one check per test, clear test names and short comments.

--------------------------------------------------------------


File: schema.sql

What it checks: the MySQL database design for code smells

Prompt:

You are a Java/SQL developer reviewing the MySQL schema for a banking management system app. The schema creates a database with three tables: customers, accounts, transactions. Check the schema for code smells and design problems, such as wrong data types, missing primary or foreign keys, column sizes that don't match the data the app stores. Keep the explanation simple and beginner friendly, list each issue in one line, and suggest a fix for each one. Make the code cleaner and more easily readable if possible.
