package servlet;

import exception.AccountNotFoundException;
import exception.InsufficientBalanceException;
import exception.InvalidAmountException;
import service.BankService;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class TransferServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private BankService bankService = new BankService();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String from = request.getParameter("fromAccount");
        String to = request.getParameter("toAccount");
        double amount = Double.parseDouble(request.getParameter("amount"));

        try {
            bankService.transferFunds(from, to, amount);
            response.sendRedirect("transfer.jsp?success=1");
        } catch (InvalidAmountException | AccountNotFoundException | InsufficientBalanceException e) {
            response.sendRedirect("transfer.jsp?error=" + e.getMessage());
        }
    }
}