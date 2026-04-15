package com.bank.model;

/**
 * Model class representing a bank transaction.
 */
public class Transaction {
    private int transactionId;
    private int accountNo;
    private String type; // Deposit, Withdrawal, Transfer
    private double amount;
    private String timestamp;

    public Transaction() {}

    public Transaction(int transactionId, int accountNo, String type, double amount, String timestamp) {
        this.transactionId = transactionId;
        this.accountNo = accountNo;
        this.type = type;
        this.amount = amount;
        this.timestamp = timestamp;
    }

    // Getters and Setters
    public int getTransactionId() { return transactionId; }
    public void setTransactionId(int transactionId) { this.transactionId = transactionId; }

    public int getAccountNo() { return accountNo; }
    public void setAccountNo(int accountNo) { this.accountNo = accountNo; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }

    @Override
    public String toString() {
        return String.format("%s | %-10s | %10.2f | %s", transactionId, type, amount, timestamp);
    }
}
