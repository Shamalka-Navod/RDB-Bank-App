<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%
String account = request.getParameter("accountNumber");
String provider = request.getParameter("billType");
String reference = request.getParameter("referenceNumber");
String amount = request.getParameter("amount");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Payment Receipt</title>
    <link rel="stylesheet" href="style.css">
</head>
<body class="dashboard-body">

<div class="page-wrapper">
    <div class="form-container">
        <img src="images/logo.png" class="bank-logo" alt="Bank Logo">

        <h2>Payment Successful</h2>

        <% if(account == null || provider == null || reference == null || amount == null){ %>
            <p class="error">No receipt data found. Please complete a bill payment first.</p>
        <% } else { %>
            <p><b>Bank Account :</b> <%= account %></p>
            <p><b>Provider :</b> <%= provider %></p>
            <p><b>Reference No :</b> <%= reference %></p>
            <p><b>Amount :</b> LKR <%= amount %></p>

            <p class="success">Your bill payment was completed successfully.</p>

            <button onclick="window.print()">Download / Print Receipt</button>
            <br><br>
        <% } %>

        <a class="btn-link" href="dashboard.jsp">Back to Dashboard</a>
    </div>
</div>

</body>
</html>