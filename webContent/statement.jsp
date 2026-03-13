<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="service.BankService" %>
<%@ page import="service.StatementService" %>
<%@ page import="model.Account" %>
<%@ page import="java.util.List" %>

<%
    if (session == null || session.getAttribute("username") == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    String username = (String) session.getAttribute("username");
    BankService bankService = new BankService();
    List<Account> accounts = bankService.getAccountsByUsername(username);

    String statementText = "";
    String selectedAccount = request.getParameter("accountNumber");

    if (selectedAccount != null && !selectedAccount.trim().isEmpty()) {
        StatementService statementService = new StatementService();
        statementText = statementService.generateStatement(selectedAccount);
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Statement</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<div class="page-wrapper">
    <div class="form-container large">

        <div class="top-nav">
            <div class="nav-brand">
                <img src="images/logo.png" class="nav-logo" alt="Bank Logo">
                <div>
                    <div class="nav-title">Rajarata Bank</div>
                    <div class="nav-subtitle">Digital Banking Statement Center</div>
                </div>
            </div>
            <div class="nav-links">
                <a href="dashboard.jsp">Dashboard</a>
                <a href="transfer.jsp">Transfer</a>
                <a href="billpay.jsp">Bills</a>
                <a href="loan.jsp">Loan</a>
            </div>
        </div>

        <div class="card">
            <h2>Account Statement</h2>
            <p class="small-text">Select an account to view the transaction statement.</p>

            <form method="get" action="statement.jsp">
                <label>Select Account</label>
                <select name="accountNumber" required>
                    <option value="">-- Select Account --</option>
                    <% for(Account a : accounts){ %>
                        <option value="<%= a.getAccountNumber() %>"
                            <%= (selectedAccount != null && selectedAccount.equals(a.getAccountNumber())) ? "selected" : "" %>>
                            <%= a.getAccountNumber() %> - <%= a.getAccountType() %>
                        </option>
                    <% } %>
                </select>

                <input type="submit" value="View Statement">
            </form>
        </div>

        <% if(statementText != null && !statementText.isEmpty()){ %>
            <div class="card">
                <h3>Statement Details</h3>
                <textarea readonly><%= statementText %></textarea>
            </div>
        <% } %>

        <div class="action-links">
            <a class="btn-link" href="dashboard.jsp">Back to Dashboard</a>
        </div>

    </div>
</div>
</body>
</html>