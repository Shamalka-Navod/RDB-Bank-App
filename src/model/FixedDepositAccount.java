package model;

public class FixedDepositAccount extends Account {
    private double interestRate;
    private int durationMonths;
    private double penaltyRate;

    public FixedDepositAccount() {
        super();
    }

    public FixedDepositAccount(String accountNumber, String customerUsername, double balance,
                               double interestRate, int durationMonths, double penaltyRate) {
        super(accountNumber, customerUsername, balance, "FIXED");
        this.interestRate = interestRate;
        this.durationMonths = durationMonths;
        this.penaltyRate = penaltyRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    public double getPenaltyRate() {
        return penaltyRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public void setDurationMonths(int durationMonths) {
        this.durationMonths = durationMonths;
    }

    public void setPenaltyRate(double penaltyRate) {
        this.penaltyRate = penaltyRate;
    }

    @Override
    public boolean withdraw(double amount) {
        return false;
    }

    @Override
    public double calculateInterest() {
        return getBalance() * interestRate / 100.0;
    }

    public double earlyWithdrawalPenalty(double amount) {
        return amount * penaltyRate / 100.0;
    }

    @Override
    public String toString() {
        return getAccountNumber() + "," + getCustomerUsername() + "," + getBalance() + "," +
               getAccountType() + "," + interestRate + "," + durationMonths + "," + penaltyRate;
    }
}