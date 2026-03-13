package service;

import exception.AccountNotFoundException;
import exception.InsufficientBalanceException;
import exception.InvalidAmountException;
import model.Account;
import model.BillPayment;
import model.CheckingAccount;
import model.FixedDepositAccount;
import model.Loan;
import model.Notification;
import model.SavingsAccount;
import model.StudentAccount;
import model.Transaction;
import util.FileManager;
import util.IdGenerator;
import util.ValidationUtil;

import java.util.List;

public class BankService {

    private FileManager fileManager = new FileManager();

    public SavingsAccount createSavingsAccount(String username, double interestRate, double withdrawLimit) {
        SavingsAccount account = new SavingsAccount(
                IdGenerator.generateAccountId(),
                username,
                0.0,
                interestRate,
                withdrawLimit
        );
        fileManager.saveAccount(account);
        return account;
    }

    public CheckingAccount createCheckingAccount(String username, double overdraftLimit) {
        CheckingAccount account = new CheckingAccount(
                IdGenerator.generateAccountId(),
                username,
                0.0,
                overdraftLimit
        );
        fileManager.saveAccount(account);
        return account;
    }

    public StudentAccount createStudentAccount(String username, double minimumBalance) {
        StudentAccount account = new StudentAccount(
                IdGenerator.generateAccountId(),
                username,
                0.0,
                minimumBalance
        );
        fileManager.saveAccount(account);
        return account;
    }

    public FixedDepositAccount createFixedDepositAccount(String username, double amount,
                                                         double interestRate, int months, double penaltyRate) {
        FixedDepositAccount account = new FixedDepositAccount(
                IdGenerator.generateAccountId(),
                username,
                amount,
                interestRate,
                months,
                penaltyRate
        );
        fileManager.saveAccount(account);
        return account;
    }

    public void deposit(String accountNumber, double amount)
            throws InvalidAmountException, AccountNotFoundException {

        if (!ValidationUtil.isPositiveAmount(amount)) {
            throw new InvalidAmountException("Invalid deposit amount.");
        }

        Account acc = fileManager.getAccount(accountNumber);
        if (acc == null) {
            throw new AccountNotFoundException("Account not found.");
        }

        acc.deposit(amount);
        fileManager.saveAccount(acc);

        fileManager.saveTransaction(new Transaction(
                IdGenerator.generateTransactionId(),
                accountNumber,
                "DEPOSIT",
                amount,
                "Cash deposit"
        ));

        fileManager.saveNotification(new Notification(
                IdGenerator.generateNotificationId(),
                acc.getCustomerUsername(),
                "Deposit successful: " + amount + " to " + accountNumber
        ));
    }

    public void withdraw(String accountNumber, double amount)
            throws InvalidAmountException, AccountNotFoundException, InsufficientBalanceException {

        if (!ValidationUtil.isPositiveAmount(amount)) {
            throw new InvalidAmountException("Invalid withdrawal amount.");
        }

        Account acc = fileManager.getAccount(accountNumber);
        if (acc == null) {
            throw new AccountNotFoundException("Account not found.");
        }

        boolean success = acc.withdraw(amount);
        if (!success) {
            throw new InsufficientBalanceException("Insufficient balance or withdrawal not allowed.");
        }

        fileManager.saveAccount(acc);

        fileManager.saveTransaction(new Transaction(
                IdGenerator.generateTransactionId(),
                accountNumber,
                "WITHDRAW",
                amount,
                "Cash withdrawal"
        ));

        fileManager.saveNotification(new Notification(
                IdGenerator.generateNotificationId(),
                acc.getCustomerUsername(),
                "Withdrawal successful: " + amount + " from " + accountNumber
        ));
    }

    public void transferFunds(String fromAccount, String toAccount, double amount)
            throws InvalidAmountException, AccountNotFoundException, InsufficientBalanceException {

        if (!ValidationUtil.isPositiveAmount(amount)) {
            throw new InvalidAmountException("Invalid transfer amount.");
        }

        Account from = fileManager.getAccount(fromAccount);
        Account to = fileManager.getAccount(toAccount);

        if (from == null || to == null) {
            throw new AccountNotFoundException("One or both accounts not found.");
        }

        if (!from.withdraw(amount)) {
            throw new InsufficientBalanceException("Transfer failed due to insufficient balance.");
        }

        to.deposit(amount);

        fileManager.saveAccount(from);
        fileManager.saveAccount(to);

        fileManager.saveTransaction(new Transaction(
                IdGenerator.generateTransactionId(),
                fromAccount,
                "TRANSFER_OUT",
                amount,
                "Transfer to " + toAccount
        ));

        fileManager.saveTransaction(new Transaction(
                IdGenerator.generateTransactionId(),
                toAccount,
                "TRANSFER_IN",
                amount,
                "Transfer from " + fromAccount
        ));

        fileManager.saveNotification(new Notification(
                IdGenerator.generateNotificationId(),
                from.getCustomerUsername(),
                "Transfer successful: " + amount + " from " + fromAccount + " to " + toAccount
        ));
    }

    public double getBalance(String accountNumber) throws AccountNotFoundException {
        Account acc = fileManager.getAccount(accountNumber);
        if (acc == null) {
            throw new AccountNotFoundException("Account not found.");
        }
        return acc.getBalance();
    }

    public Account getPrimaryAccount(String username) {
        return fileManager.getAccountByUsername(username);
    }

    public List<Account> getAccountsByUsername(String username) {
        return fileManager.getAccountsByUsername(username);
    }

    public List<Transaction> getTransactionHistory(String accountNumber) {
        return fileManager.getTransactionsByAccount(accountNumber);
    }

    public Loan applyLoan(String username, double amount, int months) {
        Loan loan = new Loan(
                IdGenerator.generateLoanId(),
                username,
                amount,
                12.0,
                months,
                "PENDING"
        );
        fileManager.saveLoan(loan);

        fileManager.saveNotification(new Notification(
                IdGenerator.generateNotificationId(),
                username,
                "Loan application submitted: " + amount
        ));

        return loan;
    }

    public void payBill(String accountNumber, String billType, double amount)
            throws InvalidAmountException, AccountNotFoundException, InsufficientBalanceException {

        if (!ValidationUtil.isPositiveAmount(amount)) {
            throw new InvalidAmountException("Invalid bill amount.");
        }

        Account acc = fileManager.getAccount(accountNumber);
        if (acc == null) {
            throw new AccountNotFoundException("Account not found.");
        }

        if (!acc.withdraw(amount)) {
            throw new InsufficientBalanceException("Bill payment failed.");
        }

        fileManager.saveAccount(acc);
        fileManager.saveBillPayment(new BillPayment(
                IdGenerator.generateBillId(),
                accountNumber,
                billType,
                amount
        ));

        fileManager.saveTransaction(new Transaction(
                IdGenerator.generateTransactionId(),
                accountNumber,
                "BILL_PAYMENT",
                amount,
                "Bill payment: " + billType
        ));

        fileManager.saveNotification(new Notification(
                IdGenerator.generateNotificationId(),
                acc.getCustomerUsername(),
                "Bill payment successful: " + billType + " amount " + amount
        ));
    }
}