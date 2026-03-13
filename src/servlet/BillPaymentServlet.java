package servlet;

import exception.AccountNotFoundException;
import exception.InsufficientBalanceException;
import exception.InvalidAmountException;
import service.BillPaymentService;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.net.URLEncoder;

public class BillPaymentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private BillPaymentService billPaymentService = new BillPaymentService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accountNumber = request.getParameter("accountNumber");
        String billType = request.getParameter("billType");
        String referenceNumber = request.getParameter("referenceNumber");
        String amountText = request.getParameter("amount");

        try {
            double amount = Double.parseDouble(amountText);

            billPaymentService.pay(accountNumber, billType, amount);

            response.sendRedirect(
                "billreceipt.jsp?accountNumber=" + URLEncoder.encode(accountNumber, "UTF-8")
                + "&billType=" + URLEncoder.encode(billType, "UTF-8")
                + "&referenceNumber=" + URLEncoder.encode(referenceNumber, "UTF-8")
                + "&amount=" + URLEncoder.encode(String.valueOf(amount), "UTF-8")
            );

        } catch (NumberFormatException e) {
            response.sendRedirect("billpay.jsp?error=Invalid amount");
        } catch (InvalidAmountException | AccountNotFoundException | InsufficientBalanceException e) {
            response.sendRedirect("billpay.jsp?error=" + URLEncoder.encode(e.getMessage(), "UTF-8"));
        }
    }
}