package com.banking.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.banking.exception.InsufficientBalanceException;
import com.banking.model.Account;
import com.banking.model.CurrentAccount;
import com.banking.model.SavingsAccount;

/**
 * Unit tests for Account and its subclasses (CurrentAccount, SavingsAccount).
 * Covers deposits, withdrawals, the balance rules, and the savings withdrawal limit.
 * No database is needed: these tests only use the model classes.
 */
public class AccountTest {

	// allowed rounding difference when comparing double values
	private static final double DELTA = 0.001;

	private Account current;
	private Account savings;

	// runs before every test, so each test starts with fresh accounts
	@BeforeEach
	public void setUp() {
		current = new CurrentAccount(100000000001L, 1);
		savings = new SavingsAccount(100000000002L, 2);
	}

	// ---------------- NEW ACCOUNT ----------------

	@Test
	public void newAccount_startsWithZeroBalance() {
		assertEquals(0.0, current.getBalance(), DELTA);
		assertEquals(0.0, savings.getBalance(), DELTA);
	}

	@Test
	public void newAccount_createdDateIsToday() {
		assertEquals(LocalDate.now(), current.getCDate());
	}

	@Test
	public void newAccount_storesNumberCustomerAndType() {
		assertEquals(100000000001L, current.getAccNumb());
		assertEquals(1L, current.getCustId());
		assertEquals("Current", current.getAccType());
		assertEquals("Savings", savings.getAccType());
	}

	// ---------------- DEPOSIT ----------------

	@Test
	public void deposit_validAmount_increasesBalance() {
		current.deposit(500.0);
		assertEquals(500.0, current.getBalance(), DELTA);
	}

	@Test
	public void deposit_twice_addsBothAmounts() {
		current.deposit(100.0);
		current.deposit(250.50);
		assertEquals(350.50, current.getBalance(), DELTA);
	}

	@Test
	public void deposit_zero_throwsIllegalArgumentException() {
		assertThrows(IllegalArgumentException.class, () -> current.deposit(0));
	}

	@Test
	public void deposit_negative_throwsIllegalArgumentException() {
		assertThrows(IllegalArgumentException.class, () -> current.deposit(-50.0));
	}

	@Test
	public void deposit_failed_leavesBalanceUnchanged() {
		current.deposit(100.0);
		assertThrows(IllegalArgumentException.class, () -> current.deposit(-10.0));
		assertEquals(100.0, current.getBalance(), DELTA);
	}

	// ---------------- WITHDRAW ----------------

	@Test
	public void withdraw_validAmount_decreasesBalance() throws InsufficientBalanceException {
		current.deposit(1000.0);
		current.withdraw(400.0);
		assertEquals(600.0, current.getBalance(), DELTA);
	}

	@Test
	public void withdraw_exactBalance_leavesZero() throws InsufficientBalanceException {
		current.deposit(300.0);
		current.withdraw(300.0);
		assertEquals(0.0, current.getBalance(), DELTA);
	}

	@Test
	public void withdraw_moreThanBalance_throwsInsufficientBalanceException() {
		current.deposit(100.0);
		InsufficientBalanceException e = assertThrows(InsufficientBalanceException.class,
				() -> current.withdraw(100.01));
		assertEquals("There is not enough balance", e.getMessage());
	}

	@Test
	public void withdraw_moreThanBalance_leavesBalanceUnchanged() {
		current.deposit(100.0);
		assertThrows(InsufficientBalanceException.class, () -> current.withdraw(500.0));
		assertEquals(100.0, current.getBalance(), DELTA);
	}

	@Test
	public void withdraw_zero_throwsIllegalArgumentException() {
		current.deposit(100.0);
		assertThrows(IllegalArgumentException.class, () -> current.withdraw(0));
	}

	@Test
	public void withdraw_negative_throwsIllegalArgumentException() {
		current.deposit(100.0);
		assertThrows(IllegalArgumentException.class, () -> current.withdraw(-20.0));
	}

	// ---------------- SAVINGS LIMIT (method overriding) ----------------

	@Test
	public void savings_withdrawExactlyAtLimit_isAllowed() throws InsufficientBalanceException {
		savings.setBalance(30000.0);
		savings.withdraw(SavingsAccount.WLIMIT);
		assertEquals(5000.0, savings.getBalance(), DELTA);
	}

	@Test
	public void savings_withdrawOverLimit_throwsEvenWithEnoughBalance() {
		savings.setBalance(30000.0);
		assertThrows(IllegalArgumentException.class, () -> savings.withdraw(25000.01));
		assertEquals(30000.0, savings.getBalance(), DELTA); // nothing was taken out
	}

	@Test
	public void savings_underLimitButMoreThanBalance_throwsInsufficientBalanceException() {
		savings.setBalance(1000.0);
		assertThrows(InsufficientBalanceException.class, () -> savings.withdraw(5000.0));
	}

	@Test
	public void current_hasNoWithdrawalLimit() throws InsufficientBalanceException {
		current.setBalance(30000.0);
		current.withdraw(26000.0); // more than the savings limit, but fine for a current account
		assertEquals(4000.0, current.getBalance(), DELTA);
	}

	// ---------------- toString ----------------

	@Test
	public void toString_containsAccountDetails() {
		current.deposit(50.0);
		String text = current.toString();
		assertTrue(text.contains("100000000001"));
		assertTrue(text.contains("Current"));
		assertTrue(text.contains("50.00"));
	}
}