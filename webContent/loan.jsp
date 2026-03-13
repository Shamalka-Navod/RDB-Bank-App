<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Loan Application</title>
    <link rel="stylesheet" href="style.css">
</head>
<body class="dashboard-body">
<div class="page-wrapper">
    <div class="form-container">
        <img src="images/logo.png" class="bank-logo" alt="Bank Logo">

        <div class="brand-title">Loan Application</div>
        <div class="brand-subtitle">Apply for a personal loan easily</div>

        <% if(request.getParameter("success") != null){ %>
            <p class="success">Loan application submitted</p>
        <% } %>

        <form action="loan" method="post">
            <label>Loan Amount</label>
            <input type="text" name="amount" required>

            <label>Repayment Months</label>
            <input type="number" name="months" required>

            <input type="submit" value="Apply Loan">
        </form>

        <p class="small-text text-center"><a href="dashboard.jsp">Back to Dashboard</a></p>
    </div>
</div>
</body>
</html>