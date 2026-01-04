package com.bank.model;

import java.util.ArrayList;
import java.util.List;

public class Customer {

    private String name;
    private String phone;
    private String email;
    private String accountNumber;
    private double balance;

    private List<Transaction> transactions = new ArrayList<>();

    public Customer() {}

    public Customer(String name, String phone, String email, String accountNumber, double balance) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Getters & Setters
    public String getName() { 
    	return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }

    public void setEmail(String email) { this.email = email; }
    public void setBalance(double balance) { this.balance = balance; }

    public List<Transaction> getTransactions() { return transactions; }
    public void addTransaction(Transaction t) { transactions.add(t); }

    @Override
    public String toString() {
        return "\n--- Account Details ---\n" +
               "Name           : " + name + "\n" +
               "Phone          : " + phone + "\n" +
               "Email          : " + email + "\n" +
               "Account Number : " + accountNumber + "\n" +
               "Balance        : " + balance + "\n";
    }
}
