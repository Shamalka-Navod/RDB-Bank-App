package model;

public abstract class Account {
    private String accountNumber;
    private String customerUsername;
    private double balance;
    private String accountType;

    public Account() {
    }

    public Account(String accountNumber, String customerUsername, double balance, String accountType) {
        this.accountNumber = accountNumber;
        this.customerUsername = customerUsername;
        this.balance = balance;
        this.accountType = accountType;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getCustomerUsername() {
        return customerUsername;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setCustomerUsername(String customerUsername) {
        this.customerUsername = customerUsername;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public abstract boolean withdraw(double amount);

    public abstract double calculateInterest();
}