package com.bank.service;

import com.bank.dto.CreateAccountRequest;
import com.bank.model.Customer;

public interface AccountService {

    Customer createAccount(CreateAccountRequest req);
    Customer getAccount(String accountNumber);
    void deposit(String accountNumber, double amount);
    void withdraw(String accountNumber, double amount);
    void updateEmail(String accountNumber, String newEmail);
    void deleteAccount(String accountNumber);
}
