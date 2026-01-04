package com.bank.repository;

import java.util.HashMap;
import java.util.Map;
import com.bank.model.Customer;

public class BankRepository {

	private static Map<String, Customer> database = new HashMap<>();

	public static void save(Customer c) {
		database.put(c.getAccountNumber(), c);
	}

	public static Customer find(String accNo) {
		return database.get(accNo);
	}

	public static void delete(String accNo) {
		database.remove(accNo);
	}

	public static Map<String, Customer> findAll() {
		return database;
	}
}
