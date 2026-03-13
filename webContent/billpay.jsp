<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Bill Payment</title>
    <link rel="stylesheet" href="style.css">
</head>
<body class="dashboard-body">
<div class="page-wrapper">
    <div class="form-container">
        <img src="images/logo.png" class="bank-logo" alt="Bank Logo">

        <div class="brand-title">Bill Payment</div>
        <div class="brand-subtitle">Pay utility and service bills online</div>

        <% if(request.getParameter("success") != null){ %>
            <p class="success">Bill payment successful</p>
        <% } %>

        <% if(request.getParameter("error") != null){ %>
            <p class="error"><%= request.getParameter("error") %></p>
        <% } %>

        <form action="billpay" method="post">

    <label>Bank Account Number</label>
    <input type="text" name="accountNumber" required>

    <label>Bill Category</label>
    <select id="category" onchange="updateProviders()" required>
        <option value="">Select Category</option>
        <option value="telecom">Telecommunication</option>
        <option value="utility">Utility</option>
        <option value="tv">TV</option>
        <option value="insurance">Insurance</option>
        <option value="leasing">Leasing</option>
        <option value="education">Education</option>
        <option value="government">Government Payment</option>
    </select>

    <label>Service Provider</label>
    <select id="provider" name="billType" onchange="updateReferenceLabel()" required>
        <option value="">Select Provider</option>
    </select>

    <label id="referenceLabel">Reference Number</label>
    <input type="text" id="referenceNumber" name="referenceNumber" required>

    <label>Amount</label>
    <input type="text" name="amount" required>

    <input type="submit" value="Pay Bill">
</form>
        <p class="small-text text-center"><a href="dashboard.jsp">Back to Dashboard</a></p>
    </div>
</div>
<script>
function updateProviders() {
    var category = document.getElementById("category").value;
    var provider = document.getElementById("provider");

    provider.innerHTML = "<option value=''>Select Provider</option>";

    var options = [];

    if (category == "telecom") {
        options = ["SLT", "Dialog Homebroadband", "Dialog", "Airtel", "Mobitel", "Hutch", "Lanka Bell"];
    }

    if (category == "utility") {
        options = ["Waterboard", "CEB", "LECO"];
    }

    if (category == "tv") {
        options = ["Dialog TV"];
    }

    if (category == "insurance") {
        options = ["SLIC", "AIA", "Alliance Life", "HNB Insurance", "Janashakthi", "Ceylinco"];
    }

    if (category == "leasing") {
        options = ["UCL", "Assetline"];
    }

    if (category == "education") {
        options = ["National Institute", "Government School"];
    }

    if (category == "government") {
        options = ["Industrial Technology", "Government Institution"];
    }

    for (var i = 0; i < options.length; i++) {
        var opt = document.createElement("option");
        opt.value = options[i];
        opt.innerHTML = options[i];
        provider.appendChild(opt);
    }

    updateReferenceLabel();
}

function updateReferenceLabel() {
    var provider = document.getElementById("provider").value;
    var label = document.getElementById("referenceLabel");

    if (provider == "Dialog" || provider == "Airtel" || provider == "Mobitel" || provider == "Hutch") {
        label.innerHTML = "Mobile Number";
    } 
    else if (provider == "SLT" || provider == "Dialog Homebroadband" || provider == "Lanka Bell") {
        label.innerHTML = "Telephone / Account Number";
    } 
    else if (provider == "Waterboard" || provider == "CEB" || provider == "LECO") {
        label.innerHTML = "Utility Account Number";
    } 
    else if (provider == "Dialog TV") {
        label.innerHTML = "Subscriber Number";
    } 
    else if (provider == "SLIC" || provider == "AIA" || provider == "Alliance Life" || provider == "HNB Insurance" || provider == "Janashakthi" || provider == "Ceylinco") {
        label.innerHTML = "Policy Number";
    } 
    else if (provider == "UCL" || provider == "Assetline") {
        label.innerHTML = "Leasing Account Number";
    } 
    else if (provider == "National Institute" || provider == "Government School") {
        label.innerHTML = "Student / Reference Number";
    } 
    else if (provider == "Industrial Technology" || provider == "Government Institution") {
        label.innerHTML = "Reference Number";
    } 
    else {
        label.innerHTML = "Reference Number";
    }
}
</script>
</body>
</html>