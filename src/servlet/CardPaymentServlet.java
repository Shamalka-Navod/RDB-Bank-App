package servlet;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.net.URLEncoder;

public class CardPaymentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String cardHolderName = request.getParameter("cardHolderName");
        String cardNumber = request.getParameter("cardNumber");
        String expiryDate = request.getParameter("expiryDate");
        String cvv = request.getParameter("cvv");
        String description = request.getParameter("description");
        String amountText = request.getParameter("amount");

        try {
            double amount = Double.parseDouble(amountText);

            if (cardHolderName == null || cardHolderName.trim().isEmpty()) {
                response.sendRedirect("cardpayment.jsp?error=" + URLEncoder.encode("Card holder name is required", "UTF-8"));
                return;
            }

            if (cardNumber == null || cardNumber.trim().length() < 12) {
                response.sendRedirect("cardpayment.jsp?error=" + URLEncoder.encode("Invalid card number", "UTF-8"));
                return;
            }

            if (expiryDate == null || expiryDate.trim().isEmpty()) {
                response.sendRedirect("cardpayment.jsp?error=" + URLEncoder.encode("Expiry date is required", "UTF-8"));
                return;
            }

            if (cvv == null || cvv.trim().length() < 3) {
                response.sendRedirect("cardpayment.jsp?error=" + URLEncoder.encode("Invalid CVV", "UTF-8"));
                return;
            }

            if (description == null || description.trim().isEmpty()) {
                response.sendRedirect("cardpayment.jsp?error=" + URLEncoder.encode("Payment description is required", "UTF-8"));
                return;
            }

            if (amount <= 0) {
                response.sendRedirect("cardpayment.jsp?error=" + URLEncoder.encode("Invalid amount", "UTF-8"));
                return;
            }

            response.sendRedirect(
                "cardreceipt.jsp?cardHolderName=" + URLEncoder.encode(cardHolderName, "UTF-8")
                + "&cardNumber=" + URLEncoder.encode(cardNumber, "UTF-8")
                + "&description=" + URLEncoder.encode(description, "UTF-8")
                + "&amount=" + URLEncoder.encode(String.valueOf(amount), "UTF-8")
            );

        } catch (NumberFormatException e) {
            response.sendRedirect("cardpayment.jsp?error=" + URLEncoder.encode("Invalid amount", "UTF-8"));
        }
    }
}