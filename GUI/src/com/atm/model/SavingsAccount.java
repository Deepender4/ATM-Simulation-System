package com.atm.model;

public class SavingsAccount extends Account {
    private double interestRate;
    public SavingsAccount(int accountId, double balance, double interestRate) { super(accountId, balance); this.interestRate = interestRate; }
    @Override public synchronized void deposit(double amount) { if (amount <= 0) throw new IllegalArgumentException("Amount must be positive"); this.balance += amount; }
    @Override public synchronized void withdraw(double amount) throws com.atm.exceptions.InsufficientBalanceException { if (amount <= 0) throw new IllegalArgumentException("Amount must be positive"); if (amount > balance) throw new com.atm.exceptions.InsufficientBalanceException("Insufficient funds"); this.balance -= amount; }
    public double calculateInterest() { return this.balance * interestRate / 100.0; }
}
