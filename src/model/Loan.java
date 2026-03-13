package model;

public class Loan {
    private String loanId;
    private String customerUsername;
    private double amount;
    private double interestRate;
    private int months;
    private String status;

    public Loan() {
    }

    public Loan(String loanId, String customerUsername, double amount, double interestRate, int months, String status) {
        this.loanId = loanId;
        this.customerUsername = customerUsername;
        this.amount = amount;
        this.interestRate = interestRate;
        this.months = months;
        this.status = status;
    }

    public String getLoanId() {
        return loanId;
    }

    public String getCustomerUsername() {
        return customerUsername;
    }

    public double getAmount() {
        return amount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getMonths() {
        return months;
    }

    public String getStatus() {
        return status;
    }

    public void setLoanId(String loanId) {
        this.loanId = loanId;
    }

    public void setCustomerUsername(String customerUsername) {
        this.customerUsername = customerUsername;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public void setMonths(int months) {
        this.months = months;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getMonthlyInstallment() {
        return (amount + (amount * interestRate / 100.0)) / months;
    }

    @Override
    public String toString() {
        return loanId + "," + customerUsername + "," + amount + "," + interestRate + "," + months + "," + status;
    }
}