package com.bank.dao;

import com.bank.model.Transaction;
import java.util.List;

public interface TransactionDAO {
    boolean logTransaction(int accountNo, String type, double amount);
    List<Transaction> getHistory(int accountNo);
    List<Transaction> getMiniStatement(int accountNo, int limit);
}
