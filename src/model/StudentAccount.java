package model;

public class StudentAccount extends Account {
    private double minimumBalance;

    public StudentAccount() {
        super();
    }

    public StudentAccount(String accountNumber, String customerUsername, double balance, double minimumBalance) {
        super(accountNumber, customerUsername, balance, "STUDENT");
        this.minimumBalance = minimumBalance;
    }

    public double getMinimumBalance() {
        return minimumBalance;
    }

    public void setMinimumBalance(double minimumBalance) {
        this.minimumBalance = minimumBalance;
    }

    @Override
    public boolean withdraw(double amount) {
        if ((getBalance() - amount) < minimumBalance) {
            return false;
        }
        setBalance(getBalance() - amount);
        return true;
    }

    @Override
    public double calculateInterest() {
        return getBalance() * 3.0 / 100.0;
    }

    @Override
    public String toString() {
        return getAccountNumber() + "," + getCustomerUsername() + "," + getBalance() + "," +
               getAccountType() + "," + minimumBalance;
    }
}