package model;

public class SavingsAccount extends Account {
    private double interestRate;
    private double withdrawLimit;

    public SavingsAccount() {
        super();
    }

    public SavingsAccount(String accountNumber, String customerUsername, double balance,
                          double interestRate, double withdrawLimit) {
        super(accountNumber, customerUsername, balance, "SAVINGS");
        this.interestRate = interestRate;
        this.withdrawLimit = withdrawLimit;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getWithdrawLimit() {
        return withdrawLimit;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public void setWithdrawLimit(double withdrawLimit) {
        this.withdrawLimit = withdrawLimit;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > withdrawLimit || amount > getBalance()) {
            return false;
        }
        setBalance(getBalance() - amount);
        return true;
    }

    @Override
    public double calculateInterest() {
        return getBalance() * interestRate / 100.0;
    }

    @Override
    public String toString() {
        return getAccountNumber() + "," + getCustomerUsername() + "," + getBalance() + "," +
               getAccountType() + "," + interestRate + "," + withdrawLimit;
    }
}