<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="service.BankService" %>
<%@ page import="service.NotificationService" %>
<%@ page import="model.Account" %>
<%@ page import="model.Notification" %>
<%@ page import="model.Transaction" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>

<%
    if (session == null || session.getAttribute("username") == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    String username = (String) session.getAttribute("username");
    BankService bankService = new BankService();
    NotificationService notificationService = new NotificationService();

    List<Account> accounts = null;
    List<Notification> notifications = null;
    List<Transaction> recentTransactions = new ArrayList<Transaction>();

    double totalBalance = 0;
    String primaryAccountNumber = "";

    try {
        accounts = bankService.getAccountsByUsername(username);
        if (accounts == null) {
            accounts = new ArrayList<Account>();
        }

        for (Account a : accounts) {
            totalBalance += a.getBalance();
        }

        if (accounts.size() > 0) {
            primaryAccountNumber = accounts.get(0).getAccountNumber();
            recentTransactions = bankService.getTransactionHistory(primaryAccountNumber);
            if (recentTransactions == null) {
                recentTransactions = new ArrayList<Transaction>();
            }
        }

        notifications = notificationService.getNotifications(username);
        if (notifications == null) {
            notifications = new ArrayList<Notification>();
        }
    } catch (Exception e) {
        accounts = new ArrayList<Account>();
        notifications = new ArrayList<Notification>();
        recentTransactions = new ArrayList<Transaction>();
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Dashboard</title>
    <link rel="stylesheet" href="style.css">
</head>
<body class="dashboard-body">

<div class="sidebar-layout">

    <aside class="sidebar">
        <div class="sidebar-brand">
            <img src="images/logo.png" class="sidebar-logo" alt="Bank Logo">
            <h2>Rajarata Bank</h2>
            <p>Digital Banking</p>
        </div>

        <nav class="sidebar-menu">
            <a href="dashboard.jsp" class="active">Dashboard</a>
            <a href="transfer.jsp">Transfer Funds</a>
            <a href="billpay.jsp">Bill Payments</a>
            <a href="cardpayment.jsp">Card Payment</a>
            <a href="loan.jsp">Loan Application</a>
            <a href="statement.jsp">Statements</a>
            <a href="login.jsp">Logout</a>
        </nav>
    </aside>

    <main class="main-content">

        <div class="main-topbar">
            <div>
                <h1>Welcome, <%= username %></h1>
                <p>Manage your finances from your personal banking dashboard</p>
            </div>
        </div>

        <% if(request.getParameter("deposit") != null){ %>
            <p class="success">Deposit successful</p>
        <% } %>

        <% if(request.getParameter("withdraw") != null){ %>
            <p class="success">Withdrawal successful</p>
        <% } %>

        <% if(request.getParameter("error") != null){ %>
            <p class="error"><%= request.getParameter("error") %></p>
        <% } %>

        <div class="stats-row">
            <div class="stat-card">
                <div class="stat-icon">💳</div>
                <h4>Total Accounts</h4>
                <p><%= accounts.size() %></p>
            </div>

            <div class="stat-card">
                <div class="stat-icon">💰</div>
                <h4>Total Balance</h4>
                <p>LKR <%= totalBalance %></p>
            </div>

            <div class="stat-card">
                <div class="stat-icon">✅</div>
                <h4>Account Status</h4>
                <p>Active</p>
            </div>
        </div>

        <div class="main-grid">

            <div class="left-panel">
                <div class="content-card">
                    <div class="card-header">
                        <h3>Your Accounts</h3>
                    </div>

                    <table class="modern-table">
                        <tr>
                            <th>Account Number</th>
                            <th>Type</th>
                            <th>Balance</th>
                        </tr>

                        <% if(accounts.size() > 0){ %>
                            <% for(Account a : accounts){ %>
                            <tr>
                                <td><%= a.getAccountNumber() %></td>
                                <td><span class="badge"><%= a.getAccountType() %></span></td>
                                <td>LKR <%= a.getBalance() %></td>
                            </tr>
                            <% } %>
                        <% } else { %>
                            <tr>
                                <td colspan="3">No accounts found</td>
                            </tr>
                        <% } %>
                    </table>
                </div>

                <div class="content-card">
                    <div class="card-header">
                        <h3>Recent Transactions</h3>
                        <% if(primaryAccountNumber != null && !primaryAccountNumber.isEmpty()){ %>
                            <p class="small-text">Showing transactions for account: <%= primaryAccountNumber %></p>
                        <% } %>
                    </div>

                    <table class="modern-table">
                        <tr>
                            <th>Type</th>
                            <th>Amount</th>
                            <th>Description</th>
                        </tr>

                        <% if(recentTransactions.size() > 0){ %>
                            <%
                                int start = recentTransactions.size() - 1;
                                int end = Math.max(recentTransactions.size() - 5, 0);
                                for(int i = start; i >= end; i--){
                                    Transaction t = recentTransactions.get(i);
                            %>
                            <tr>
                                <td><span class="badge transaction-badge"><%= t.getType() %></span></td>
                                <td>LKR <%= t.getAmount() %></td>
                                <td><%= t.getDescription() %></td>
                            </tr>
                            <% } %>
                        <% } else { %>
                            <tr>
                                <td colspan="3">No transactions found</td>
                            </tr>
                        <% } %>
                    </table>
                </div>

                <div class="content-card">
                    <div class="card-header">
                        <h3>Quick Actions</h3>
                    </div>

                    <div class="quick-actions">
                        <a class="action-card" href="transfer.jsp">
                            <div class="action-icon">🔁</div>
                            <h4>Transfer Funds</h4>
                            <p>Send money between accounts securely.</p>
                        </a>

                        <a class="action-card" href="billpay.jsp">
                            <div class="action-icon">🧾</div>
                            <h4>Pay Bills</h4>
                            <p>Pay utility and service bills online.</p>
                        </a>

                        <a class="action-card" href="loan.jsp">
                            <div class="action-icon">🏦</div>
                            <h4>Apply Loan</h4>
                            <p>Submit your personal loan request.</p>
                        </a>

                        <a class="action-card" href="statement.jsp">
                            <div class="action-icon">📄</div>
                            <h4>View Statement</h4>
                            <p>Check your account transactions.</p>
                        </a>

                        <a class="action-card" href="cardpayment.jsp">
                            <div class="action-icon">💳</div>
                            <h4>Card Payment</h4>
                            <p>Pay using your debit or credit card details.</p>
                        </a>
                    </div>
                </div>
            </div>

            <div class="right-panel">
                <div class="content-card profile-card">
                    <div class="profile-top">
                        <img src="images/logo.png" class="profile-logo" alt="Profile Logo">
                        <div>
                            <h3><%= username %></h3>
                            <p>Customer Account</p>
                        </div>
                    </div>

                    <div class="profile-details">
                        <div class="profile-row">
                            <span>Username</span>
                            <strong><%= username %></strong>
                        </div>
                        <div class="profile-row">
                            <span>Total Accounts</span>
                            <strong><%= accounts.size() %></strong>
                        </div>
                        <div class="profile-row">
                            <span>Status</span>
                            <strong>Active</strong>
                        </div>
                    </div>
                </div>

                <div class="content-card">
                    <div class="card-header">
                        <h3>Deposit Money</h3>
                    </div>

                    <form action="deposit" method="post">
                        <label>Account Number</label>
                        <input type="text" name="accountNumber" required>

                        <label>Amount</label>
                        <input type="text" name="amount" required>

                        <input type="submit" value="Deposit">
                    </form>
                </div>

                <div class="content-card">
                    <div class="card-header">
                        <h3>Withdraw Money</h3>
                    </div>

                    <form action="withdraw" method="post">
                        <label>Account Number</label>
                        <input type="text" name="accountNumber" required>

                        <label>Amount</label>
                        <input type="text" name="amount" required>

                        <input type="submit" value="Withdraw">
                    </form>
                </div>

                <div class="content-card">
                    <div class="card-header">
                        <h3>Recent Notifications</h3>
                    </div>

                    <div class="notification-list">
                        <% if(notifications.size() > 0){ %>
                            <% for(int i = notifications.size() - 1; i >= 0 && i >= notifications.size() - 4; i--){ %>
                                <div class="notification-item">
                                    <span class="notification-dot"></span>
                                    <div><%= notifications.get(i).getMessage() %></div>
                                </div>
                            <% } %>
                        <% } else { %>
                            <p class="small-text">No notifications available</p>
                        <% } %>
                    </div>
                </div>
            </div>

        </div>
    </main>

</div>

</body>
</html>