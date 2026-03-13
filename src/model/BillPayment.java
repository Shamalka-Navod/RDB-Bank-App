package model;

public class BillPayment {
    private String billId;
    private String accountNumber;
    private String billType;
    private double amount;

    public BillPayment() {
    }

    public BillPayment(String billId, String accountNumber, String billType, double amount) {
        this.billId = billId;
        this.accountNumber = accountNumber;
        this.billType = billType;
        this.amount = amount;
    }

    public String getBillId() {
        return billId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getBillType() {
        return billType;
    }

    public double getAmount() {
        return amount;
    }

    public void setBillId(String billId) {
        this.billId = billId;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBillType(String billType) {
        this.billType = billType;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return billId + "," + accountNumber + "," + billType + "," + amount;
    }
}