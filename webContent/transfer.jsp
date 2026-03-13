<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Transfer Funds</title>
    <link rel="stylesheet" href="style.css">
</head>
<body class="dashboard-body">
<div class="page-wrapper">
    <div class="form-container">
        <img src="images/logo.png" class="bank-logo" alt="Bank Logo">

        <div class="brand-title">Transfer Funds</div>
        <div class="brand-subtitle">Move money securely between accounts</div>

        <% if(request.getParameter("success") != null){ %>
            <p class="success">Transfer successful</p>
        <% } %>

        <% if(request.getParameter("error") != null){ %>
            <p class="error"><%= request.getParameter("error") %></p>
        <% } %>

        <form action="transfer" method="post">
            <label>From Account</label>
            <input type="text" name="fromAccount" required>

            <label>To Account</label>
            <input type="text" name="toAccount" required>

            <label>Amount</label>
            <input type="text" name="amount" required>

            <input type="submit" value="Transfer Now">
        </form>

        <p class="small-text text-center"><a href="dashboard.jsp">Back to Dashboard</a></p>
    </div>
</div>
</body>
</html>