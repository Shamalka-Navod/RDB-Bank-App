<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Rajarata Bank Register</title>
    <link rel="stylesheet" href="style.css">
</head>
<body class="auth-body">
<div class="auth-wrapper">
    <div class="auth-left">
        <div class="auth-overlay">
            <img src="images/logo.png" class="auth-logo" alt="Bank Logo">
            <h1>Rajarata Bank</h1>
            <p>Create your digital banking account and manage deposits, transfers, bills and loans easily.</p>
        </div>
    </div>

    <div class="auth-right">
        <div class="auth-card">
            <h2>Create Account</h2>
            <p class="small-text">Register to access the Rajarata Bank portal</p>

            <% if(request.getParameter("error") != null){ %>
                <p class="error">Username already exists</p>
            <% } %>

            <form action="register" method="post">
                <label>Username</label>
                <input type="text" name="username" required>

                <label>Password</label>
                <input type="password" name="password" required>

                <label>Email</label>
                <input type="email" name="email" required>

                <input type="submit" value="Register">
            </form>

            <p class="small-text text-center">
                Already have an account? <a href="login.jsp">Login</a>
            </p>
        </div>
    </div>
</div>
</body>
</html>