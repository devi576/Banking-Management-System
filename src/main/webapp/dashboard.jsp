
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.banking.model.Customer" %>

<%
    Customer customer =
        (Customer) session.getAttribute("customer");

    if (customer == null) {
        response.sendRedirect(
            request.getContextPath() + "/login.jsp"
        );
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Banking Dashboard</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f2f4f7;
            margin: 0;
        }

        .header {
            background: #1769aa;
            color: white;
            padding: 20px;
            text-align: center;
        }

        .container {
            width: 80%;
            margin: 30px auto;
        }

        .welcome {
            background: white;
            padding: 25px;
            border-radius: 10px;
            margin-bottom: 20px;
        }

        .cards {
            display: flex;
            gap: 20px;
            flex-wrap: wrap;
        }

        .card {
            background: white;
            padding: 25px;
            width: 200px;
            border-radius: 10px;
            text-align: center;
        }

        .card a {
            display: inline-block;
            background: #1769aa;
            color: white;
            padding: 10px 15px;
            text-decoration: none;
            border-radius: 5px;
        }

        .logout {
            color: white;
            text-decoration: none;
        }
    </style>
</head>

<body>

<div class="header">
    <h2>Banking Management System</h2>
    
</div>

<div class="container">

    <div class="welcome">
        <h2>Welcome, <%= customer.getFullName() %>!</h2>
        <p>Email: <%= customer.getEmail() %></p>
    </div>

    <div class="cards">

        <div class="card">
            <h3>Create Account</h3>
            <p>Open a new bank account.</p>
            <a href="create-account.jsp">Create</a>
        </div>

        <div class="card">
            <h3>View Accounts</h3>
            <p>View your bank account details.</p>
            <a href="view-accounts">View</a>
        </div>

        <div class="card">
            <h3>Deposit Money</h3>
            <p>Add money to your account.</p>
            <a href="deposit.jsp">Deposit</a>
        </div>

        <div class="card">
            <h3>Withdraw Money</h3>
            <p>Withdraw money from your account.</p>
            <a href="withdraw.jsp">Withdraw</a>
        </div>

        <div class="card">
            <h3>Transaction History</h3>
            <p>View your transactions.</p>
            <a href="transactions">History</a>
        </div>

    </div>

</div>
<div style="margin-top: 40px;">
    <a href="<%= request.getContextPath() %>/logout">
        <button type="button">Logout</button>
    </a>
</div>

</body>
</html>
