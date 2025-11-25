package com.atm.model;

public class CurrentAccount extends Account {
    public double overdraftLimit;
    public CurrentAccount(int accountId, double balance, double overdraftLimit) { super(accountId, balance); this.overdraftLimit = overdraftLimit; }
    @Override public synchronized void deposit(double amount) { if (amount <= 0) throw new IllegalArgumentException("Amount must be positive"); this.balance += amount; }
    @Override public synchronized void withdraw(double amount) throws com.atm.exceptions.InsufficientBalanceException { if (amount <= 0) throw new IllegalArgumentException("Amount must be positive"); if (amount > balance + overdraftLimit) throw new com.atm.exceptions.InsufficientBalanceException("Insufficient funds including overdraft"); this.balance -= amount; }
}
