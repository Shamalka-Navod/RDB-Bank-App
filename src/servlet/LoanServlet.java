package servlet;

import service.LoanService;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class LoanServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private LoanService loanService = new LoanService();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String username = (String) session.getAttribute("username");
        double amount = Double.parseDouble(request.getParameter("amount"));
        int months = Integer.parseInt(request.getParameter("months"));

        loanService.apply(username, amount, months);
        response.sendRedirect("loan.jsp?success=1");
    }
}