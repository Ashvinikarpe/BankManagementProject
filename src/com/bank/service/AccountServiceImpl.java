package com.bank.service;

import com.bank.dto.CreateAccountRequest;
import com.bank.exception.AccountNotFoundException;
import com.bank.exception.InsufficientBalanceException;
import com.bank.model.Customer;
import com.bank.model.Transaction;
import com.bank.repository.BankRepository;
import com.bank.util.AccountNumberGenerator;

public class AccountServiceImpl implements AccountService {

    @Override
    public Customer createAccount(CreateAccountRequest req) {
        String accNo = AccountNumberGenerator.generate();
        Customer c = new Customer(req.name, req.phone, req.email, accNo, req.initialBalance);

        // Record initial deposit if balance > 0
        if (req.initialBalance > 0) {
            c.addTransaction(new Transaction("Deposit", req.initialBalance, "Initial Balance"));
        }

        BankRepository.save(c);
        return c;
    }

    @Override
    public Customer getAccount(String accNo) {
        Customer c = BankRepository.find(accNo);
        if (c == null) throw new AccountNotFoundException("Account Not Found: " + accNo);
        return c;
    }

    @Override
    public void deposit(String accNo, double amount) {
        Customer c = getAccount(accNo);
        c.setBalance(c.getBalance() + amount);
        c.addTransaction(new Transaction("Deposit", amount, "Money Deposited"));
    }

    @Override
    public void withdraw(String accNo, double amount) {
        Customer c = getAccount(accNo);
        if (c.getBalance() < amount) throw new InsufficientBalanceException("Insufficient Balance!");
        c.setBalance(c.getBalance() - amount);
        c.addTransaction(new Transaction("Withdraw", amount, "Money Withdrawn"));
    }

    @Override
    public void updateEmail(String accNo, String newEmail) {
        Customer c = getAccount(accNo);
        c.setEmail(newEmail);
    }

    @Override
    public void deleteAccount(String accNo) {
        BankRepository.delete(accNo);
    }
}
