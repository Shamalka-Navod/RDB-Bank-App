<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Card Payment</title>
    <link rel="stylesheet" href="style.css">
</head>
<body class="dashboard-body">
<div class="page-wrapper">
    <div class="form-container">
        <img src="images/logo.png" class="bank-logo" alt="Bank Logo">

        <div class="brand-title">Card Payment</div>
        <div class="brand-subtitle">Make secure payments using your bank card</div>

        <% if(request.getParameter("error") != null){ %>
            <p class="error"><%= request.getParameter("error") %></p>
        <% } %>

        <form action="cardpayment" method="post">
            <label>Card Holder Name</label>
            <input type="text" name="cardHolderName" required>

            <label>Card Number</label>
            <input type="text" name="cardNumber" maxlength="16" required>

            <label>Expiry Date</label>
            <input type="text" name="expiryDate" placeholder="MM/YY" required>

            <label>CVV</label>
            <input type="password" name="cvv" maxlength="4" required>

            <label>Payment Description</label>
            <input type="text" name="description" required>

            <label>Amount</label>
            <input type="text" name="amount" required>

            <input type="submit" value="Pay Now">
        </form>

        <p class="small-text text-center">
            <a href="dashboard.jsp">Back to Dashboard</a>
        </p>
    </div>
</div>
</body>
</html>