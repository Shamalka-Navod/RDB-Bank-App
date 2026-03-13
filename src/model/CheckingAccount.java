package model;

public class CheckingAccount extends Account {
    private double overdraftLimit;

    public CheckingAccount() {
        super();
    }

    public CheckingAccount(String accountNumber, String customerUsername, double balance, double overdraftLimit) {
        super(accountNumber, customerUsername, balance, "CHECKING");
        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public void setOverdraftLimit(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > (getBalance() + overdraftLimit)) {
            return false;
        }
        setBalance(getBalance() - amount);
        return true;
    }

    @Override
    public double calculateInterest() {
        return 0;
    }

    @Override
    public String toString() {
        return getAccountNumber() + "," + getCustomerUsername() + "," + getBalance() + "," +
               getAccountType() + "," + overdraftLimit;
    }
}