package service;

import model.Loan;

public class LoanService {

    private BankService bankService = new BankService();

    public Loan apply(String username, double amount, int months) {
        return bankService.applyLoan(username, amount, months);
    }
}