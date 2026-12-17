package com.banking.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.banking.model.Transaction;
import com.banking.operations.BankingOperations;

/**
 * Unit tests for the Java 8 stream methods in BankingOperations:
 * filtertransactions() (lambda filter) and gettransactionsummary() (stream grouping).
 * These methods do not use the database, so no MySQL connection is needed.
 */
public class BankingOpsTest {

	private static final double DELTA = 0.001;

	private BankingOperations bank;
	private List<Transaction> transactions;

	// runs before every test: a fresh BankingOperations and a hand-made list of 5 transactions
	@BeforeEach
	public void setUp() {
		bank = new BankingOperations();

		transactions = Arrays.asList(
				new Transaction(100000000001L, "DEPOSIT", 500.0, null),
				new Transaction(100000000001L, "DEPOSIT", 250.0, null),
				new Transaction(100000000001L, "WITHDRAWAL", 100.0, null),
				new Transaction(100000000001L, "TRANSFER_OUT", 75.0, "TRF1"),
				new Transaction(100000000001L, "TRANSFER_IN", 40.0, "TRF2"));
	}

	// ---------------- filtertransactions ----------------

	@Test
	public void filter_byDeposit_returnsOnlyDeposits() {
		List<Transaction> result = bank.filtertransactions(transactions, "DEPOSIT");

		assertEquals(2, result.size());
		for (Transaction t : result) {
			assertEquals("DEPOSIT", t.getType());
		}
	}

	@Test
	public void filter_byWithdrawal_returnsOnlyWithdrawals() {
		List<Transaction> result = bank.filtertransactions(transactions, "WITHDRAWAL");

		assertEquals(1, result.size());
		assertEquals(100.0, result.get(0).getAmount(), DELTA);
	}

	@Test
	public void filter_byTransferLowercase_returnsBothTransferSides() {
		List<Transaction> result = bank.filtertransactions(transactions, "transfer");

		assertEquals(2, result.size());
		for (Transaction t : result) {
			assertTrue(t.getType().startsWith("TRANSFER"));
		}
	}

	@Test
	public void filter_emptyType_returnsEverything() {
		List<Transaction> result = bank.filtertransactions(transactions, "");

		assertEquals(5, result.size());
	}

	@Test
	public void filter_typeWithNoMatches_returnsEmptyList() {
		List<Transaction> result = bank.filtertransactions(transactions, "LOAN");

		assertTrue(result.isEmpty());
	}

	@Test
	public void filter_emptyList_returnsEmptyList() {
		List<Transaction> result = bank.filtertransactions(new ArrayList<Transaction>(), "DEPOSIT");

		assertTrue(result.isEmpty());
	}

	@Test
	public void filter_doesNotChangeOriginalList() {
		bank.filtertransactions(transactions, "DEPOSIT");

		assertEquals(5, transactions.size());
	}

	// ---------------- gettransactionsummary ----------------

	@Test
	public void summary_addsUpAmountsPerType() {
		Map<String, Double> summary = bank.gettransactionsummary(transactions);

		assertEquals(750.0, summary.get("DEPOSIT").doubleValue(), DELTA); // 500 + 250
		assertEquals(100.0, summary.get("WITHDRAWAL").doubleValue(), DELTA);
		assertEquals(75.0, summary.get("TRANSFER_OUT").doubleValue(), DELTA);
		assertEquals(40.0, summary.get("TRANSFER_IN").doubleValue(), DELTA);
	}

	@Test
	public void summary_hasOneEntryPerType() {
		Map<String, Double> summary = bank.gettransactionsummary(transactions);

		assertEquals(4, summary.size());
	}

	@Test
	public void summary_emptyList_returnsEmptyMap() {
		Map<String, Double> summary = bank.gettransactionsummary(new ArrayList<Transaction>());

		assertTrue(summary.isEmpty());
	}

	@Test
	public void summary_afterFilter_onlyHasFilteredType() {
		List<Transaction> deposits = bank.filtertransactions(transactions, "DEPOSIT");
		Map<String, Double> summary = bank.gettransactionsummary(deposits);

		assertEquals(1, summary.size());
		assertEquals(750.0, summary.get("DEPOSIT").doubleValue(), DELTA);
	}
}