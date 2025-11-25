package com.atm.model;

public abstract class Account {
    protected int accountId;
    protected double balance;
    public Account(int accountId, double balance) { this.accountId = accountId; this.balance = balance; }
    public int getAccountId() { return accountId; }
    public synchronized double getBalance() { return balance; }
    public abstract synchronized void deposit(double amount);
    public abstract synchronized void withdraw(double amount) throws com.atm.exceptions.InsufficientBalanceException;
}
