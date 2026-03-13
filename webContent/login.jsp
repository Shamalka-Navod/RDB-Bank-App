<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Rajarata Bank Login</title>
    <link rel="stylesheet" href="style.css">
</head>
<body class="auth-body">
<div class="auth-wrapper">
    <div class="auth-left">
        <div class="auth-overlay">
            <img src="images/logo.png" class="auth-logo" alt="Bank Logo">
            <h1>Rajarata Bank</h1>
            <p>Secure, modern and simple digital banking for your daily financial needs.</p>
        </div>
    </div>

    <div class="auth-right">
        <div class="auth-card">
            <h2>Welcome Back</h2>
            <p class="small-text">Login to continue to your banking dashboard</p>

            <% if(request.getParameter("error") != null){ %>
                <p class="error">Invalid username or password</p>
            <% } %>

            <% if(request.getParameter("registered") != null){ %>
                <p class="success">Registration successful. Please login.</p>
            <% } %>

            <form action="login" method="post">
                <label>Username</label>
                <input type="text" name="username" required>

                <label>Password</label>
                <input type="password" name="password" required>

                <input type="submit" value="Login">
            </form>

            <p class="small-text text-center">
                Don’t have an account? <a href="register.jsp">Register</a>
            </p>
        </div>
    </div>
</div>
</body>
</html>