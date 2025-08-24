package com.aurionpro.Model;

public class User {
    private int userId;
    private String name;
    private String username;
    private String password;
    private String pin;
    private String role;
    private double balance;
    private String accountNumber;
    private String ifscCode;

    // Default constructor
    public User() {
    }

    // Full constructor
    public User(int userId, String name, String username, String password, String pin, String role, double balance,
                String accountNumber, String ifscCode) {
        this.userId = userId;
        this.name = name;
        this.username = username;
        this.password = password;
        this.pin = pin;
        this.role = role;
        this.balance = balance;
        this.accountNumber = accountNumber;
        this.ifscCode = ifscCode;
    }

    // Constructor without userId (for inserts)
    public User(String name, String username, String password, String pin, String role, double balance,
                String accountNumber, String ifscCode) {
        this(0, name, username, password, pin, role, balance, accountNumber, ifscCode);
    }

    // Getters and Setters
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getPin() { return pin; }
    public void setPin(String pin) { this.pin = pin; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String getIfscCode() { return ifscCode; }
    public void setIfscCode(String ifscCode) { this.ifscCode = ifscCode; }
}
