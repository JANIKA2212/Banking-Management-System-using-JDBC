package com.bank.model;

/**
 * Model class representing a bank account.
 */
public class Account {
    private int accountNo;
    private String name;
    private int age;
    private String phone;
    private String address;
    private double balance;
    private String pin;

    // Default constructor
    public Account() {}

    // Parameterized constructor
    public Account(int accountNo, String name, int age, String phone, String address, double balance, String pin) {
        this.accountNo = accountNo;
        this.name = name;
        this.age = age;
        this.phone = phone;
        this.address = address;
        this.balance = balance;
        this.pin = pin;
    }

    // Getters and Setters
    public int getAccountNo() { return accountNo; }
    public void setAccountNo(int accountNo) { this.accountNo = accountNo; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public String getPin() { return pin; }
    public void setPin(String pin) { this.pin = pin; }

    @Override
    public String toString() {
        return String.format("A/C No: %d | Name: %s | Balance: %.2f", accountNo, name, balance);
    }
}
