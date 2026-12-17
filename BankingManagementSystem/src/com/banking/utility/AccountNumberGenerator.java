package com.banking.utility;

import java.util.concurrent.ThreadLocalRandom;

//the account number generator class
//generates a random 12 number account id
public class AccountNumberGenerator {

	//min value that the account can take on
	private static final long MIN = 100_000_000_000L;
	
	//max value, not inclusive (so acct number is not 13 digits)
	private static final long MAX = 1_000_000_000_000L;

	//generate method
	public static long generate() {
		
		//returns a number from min to max, inclusive of min but not of max
		return ThreadLocalRandom.current().nextLong(MIN, MAX);
	}
}
 