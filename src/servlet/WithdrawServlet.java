package servlet;

import exception.AccountNotFoundException;
import exception.InsufficientBalanceException;
import exception.InvalidAmountException;
import service.BankService;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class WithdrawServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private BankService bankService = new BankService();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accountNumber = request.getParameter("accountNumber");
        double amount = Double.parseDouble(request.getParameter("amount"));

        try {
            bankService.withdraw(accountNumber, amount);
            response.sendRedirect("dashboard.jsp?withdraw=1");
        } catch (InvalidAmountException | AccountNotFoundException | InsufficientBalanceException e) {
            response.sendRedirect("dashboard.jsp?error=" + e.getMessage());
        }
    }
}