package com.atm.model;

public class User {
    private int id;
    private String name;
    private String pin;
    private int accountId;
    public User(int id, String name, String pin, int accountId) { this.id = id; this.name = name; this.pin = pin; this.accountId = accountId; }
    public int getId() { return id; }
    public String getName() { return name; }
    public String getPin() { return pin; }
    public int getAccountId() { return accountId; }
}
