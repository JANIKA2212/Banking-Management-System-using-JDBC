package com.bank.dao;

import com.bank.model.Account;
import java.util.List;

public interface AccountDAO {
    boolean createAccount(Account account);
    Account getAccount(int accountNo);
    Account getAccountWithPin(int accountNo, String hashedPin);
    boolean updateBalance(int accountNo, double amount);
    boolean deleteAccount(int accountNo);
    boolean updateAccount(Account account);
    List<Account> getAllAccounts();
}
