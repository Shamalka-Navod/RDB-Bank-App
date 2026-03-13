package service;

import model.Transaction;
import util.FileManager;

import java.util.List;

public class StatementService {

    private FileManager fileManager = new FileManager();

    public String generateStatement(String accountNumber) {
        List<Transaction> transactions = fileManager.getTransactionsByAccount(accountNumber);

        StringBuilder sb = new StringBuilder();
        sb.append("Statement for Account: ").append(accountNumber).append("\n\n");

        for (Transaction t : transactions) {
            sb.append(t.getTransactionId())
              .append(" | ")
              .append(t.getType())
              .append(" | ")
              .append(t.getAmount())
              .append(" | ")
              .append(t.getTimestamp())
              .append(" | ")
              .append(t.getDescription())
              .append("\n");
        }

        return sb.toString();
    }
}