package model;

public class Statement {
    private String accountNumber;
    private String month;
    private String content;

    public Statement() {
    }

    public Statement(String accountNumber, String month, String content) {
        this.accountNumber = accountNumber;
        this.month = month;
        this.content = content;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getMonth() {
        return month;
    }

    public String getContent() {
        return content;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public void setContent(String content) {
        this.content = content;
    }
}