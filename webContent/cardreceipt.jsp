<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%
String cardHolderName = request.getParameter("cardHolderName");
String cardNumber = request.getParameter("cardNumber");
String description = request.getParameter("description");
String amount = request.getParameter("amount");

String maskedCard = "";
if(cardNumber != null && cardNumber.length() >= 4){
    maskedCard = "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
}
%>

<!DOCTYPE html>
<html>
<head>
    <title>Card Payment Receipt</title>
    <link rel="stylesheet" href="style.css">
</head>
<body class="dashboard-body">

<div class="page-wrapper">
    <div class="form-container">
        <img src="images/logo.png" class="bank-logo" alt="Bank Logo">

        <h2>Card Payment Successful</h2>

        <% if(cardHolderName == null || cardNumber == null || description == null || amount == null){ %>
            <p class="error">No receipt data found. Please complete a card payment first.</p>
        <% } else { %>
            <p><b>Card Holder :</b> <%= cardHolderName %></p>
            <p><b>Card Number :</b> <%= maskedCard %></p>
            <p><b>Description :</b> <%= description %></p>
            <p><b>Amount :</b> LKR <%= amount %></p>

            <p class="success">Your card payment was completed successfully.</p>

            <button onclick="window.print()">Download / Print Receipt</button>
            <br><br>
        <% } %>

        <a class="btn-link" href="dashboard.jsp">Back to Dashboard</a>
    </div>
</div>

</body>
</html>