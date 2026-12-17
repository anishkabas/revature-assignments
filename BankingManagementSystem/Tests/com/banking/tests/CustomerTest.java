package com.banking.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.banking.model.Customer;

/**
 * Unit tests for the Customer model class.
 * Checks that the constructor stores the values and that the getters and toString() return them.
 */
public class CustomerTest {

	private Customer customer;

	// runs before every test, so each test gets a fresh customer
	@BeforeEach
	public void setUp() {
		customer = new Customer(7, "Riya Sharma", "riya@example.com", "3015551234");
	}

	@Test
	public void getCustId_returnsIdFromConstructor() {
		assertEquals(7L, customer.getCustId());
	}

	@Test
	public void getName_returnsNameFromConstructor() {
		assertEquals("Riya Sharma", customer.getName());
	}

	@Test
	public void getEmail_returnsEmailFromConstructor() {
		assertEquals("riya@example.com", customer.getEmail());
	}

	@Test
	public void getPhone_returnsPhoneFromConstructor() {
		assertEquals("3015551234", customer.getPhone());
	}

	@Test
	public void toString_returnsExactExpectedText() {
		assertEquals("Customer ID: 7, Name: Riya Sharma, Email: riya@example.com, Phone: 3015551234",
				customer.toString());
	}

	@Test
	public void toString_containsAllDetails() {
		String text = customer.toString();
		assertTrue(text.contains("7"));
		assertTrue(text.contains("Riya Sharma"));
		assertTrue(text.contains("riya@example.com"));
		assertTrue(text.contains("3015551234"));
	}

	@Test
	public void twoCustomers_keepTheirOwnValues() {
		Customer other = new Customer(8, "Arjun Rao", "arjun@example.com", "2405559876");

		assertEquals("Riya Sharma", customer.getName());
		assertEquals("Arjun Rao", other.getName());
		assertEquals(7L, customer.getCustId());
		assertEquals(8L, other.getCustId());
	}
}