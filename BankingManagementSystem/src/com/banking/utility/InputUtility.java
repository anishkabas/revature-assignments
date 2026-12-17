package com.banking.utility;

import java.util.Scanner;

//this class lets you read the input fom console
//if user types something wrong, just ask again


public class InputUtility {

	private static Scanner sc = new Scanner(System.in);

	//read line of text
	public static String readString(String message) {
		System.out.println(message);
		return sc.nextLine().trim();
	}

	//read int number
	public static int readInt(String message) {
		while (true) {
			try {
				return Integer.parseInt(readString(message));
			} catch (NumberFormatException e) {
				System.out.println("Please enter a whole number.");
			}
		}
	}

	//read a long number
	public static long readLong(String message) {
		while (true) {
			try {
				return Long.parseLong(readString(message));
			} catch (NumberFormatException e) {
				System.out.println("Please enter digits only.");
			}
		}
	}

	//read a double (like for money)
	public static double readDouble(String message) {
		while (true) {
			try {
				return Double.parseDouble(readString(message));
			} catch (NumberFormatException e) {
				System.out.println("Please enter a valid amount, for example 250 or 99.50");
			}
		}
	}
}