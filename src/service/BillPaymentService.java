package service;

import exception.AccountNotFoundException;
import exception.InsufficientBalanceException;
import exception.InvalidAmountException;

public class BillPaymentService {

    private BankService bankService = new BankService();

    public void pay(String accountNumber, String billType, double amount)
            throws InvalidAmountException, AccountNotFoundException, InsufficientBalanceException {
        bankService.payBill(accountNumber, billType, amount);
    }
}