package com.bank.service;

import com.bank.dao.AccountDAO;
import com.bank.dao.AccountDAOImpl;
import com.bank.dao.TransactionDAO;
import com.bank.dao.TransactionDAOImpl;
import com.bank.model.Account;
import com.bank.model.Transaction;
import com.bank.util.SecurityHelper;

import java.util.List;

public class BankingService {
    private final AccountDAO accountDAO = new AccountDAOImpl();
    private final TransactionDAO transactionDAO = new TransactionDAOImpl();

    public boolean createAccount(String name, int age, String phone, String address, String pin) {
        String hashedPin = SecurityHelper.hashPin(pin);
        Account account = new Account(0, name, age, phone, address, 0.0, hashedPin);
        return accountDAO.createAccount(account);
    }

    public Account login(int accountNo, String pin) {
        String hashedPin = SecurityHelper.hashPin(pin);
        return accountDAO.getAccountWithPin(accountNo, hashedPin);
    }

    public double getBalance(int accountNo) {
        Account acc = accountDAO.getAccount(accountNo);
        return (acc != null) ? acc.getBalance() : -1;
    }

    public boolean deposit(int accountNo, double amount) {
        if (amount <= 0) return false;
        if (accountDAO.updateBalance(accountNo, amount)) {
            transactionDAO.logTransaction(accountNo, "DEPOSIT", amount);
            return true;
        }
        return false;
    }

    public boolean withdraw(int accountNo, double amount) {
        if (amount <= 0) return false;
        Account acc = accountDAO.getAccount(accountNo);
        if (acc != null && acc.getBalance() >= amount) {
            if (accountDAO.updateBalance(accountNo, -amount)) {
                transactionDAO.logTransaction(accountNo, "WITHDRAWAL", amount);
                return true;
            }
        }
        return false;
    }

    public boolean transfer(int fromAcc, int toAcc, double amount) {
        if (amount <= 0 || fromAcc == toAcc) return false;
        Account source = accountDAO.getAccount(fromAcc);
        Account target = accountDAO.getAccount(toAcc);

        if (source != null && target != null && source.getBalance() >= amount) {
            // Simplified "atomic" transfer (real world would use DB transactions)
            if (accountDAO.updateBalance(fromAcc, -amount)) {
                if (accountDAO.updateBalance(toAcc, amount)) {
                    transactionDAO.logTransaction(fromAcc, "TRANSFER OUT", amount);
                    transactionDAO.logTransaction(toAcc, "TRANSFER IN", amount);
                    return true;
                } else {
                    // Rollback source if target fails
                    accountDAO.updateBalance(fromAcc, amount);
                }
            }
        }
        return false;
    }

    public List<Transaction> getHistory(int accountNo) {
        return transactionDAO.getHistory(accountNo);
    }

    public List<Transaction> getMiniStatement(int accountNo) {
        return transactionDAO.getMiniStatement(accountNo, 5);
    }

    // Admin functions
    public List<Account> getAllAccounts() {
        return accountDAO.getAllAccounts();
    }

    public boolean deleteAccount(int accountNo) {
        return accountDAO.deleteAccount(accountNo);
    }

    public boolean updateAccount(Account account) {
        return accountDAO.updateAccount(account);
    }

    public void applyInterest(int accountNo, double rate) {
        Account acc = accountDAO.getAccount(accountNo);
        if (acc != null && acc.getBalance() > 0) {
            double interest = acc.getBalance() * rate / 100;
            if (accountDAO.updateBalance(accountNo, interest)) {
                transactionDAO.logTransaction(accountNo, "INTEREST", interest);
            }
        }
    }
}
