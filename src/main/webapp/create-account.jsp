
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
    <title>Create Bank Account</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f2f4f7;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
        }

        .container {
            background: white;
            padding: 30px;
            width: 350px;
            border-radius: 10px;
            box-shadow: 0 2px 12px rgba(0,0,0,0.1);
        }

        select, button {
            width: 100%;
            padding: 12px;
            margin-top: 15px;
            box-sizing: border-box;
        }

        button {
            background: #1769aa;
            color: white;
            border: none;
            cursor: pointer;
        }
    </style>
</head>

<body>

<div class="container">

    <h2>Create Bank Account</h2>

    <form action="${pageContext.request.contextPath}/create-account"
          method="post">

        <label>Select Account Type</label>

        <select name="accountType" required>
            <option value="">Choose Account Type</option>
            <option value="SAVINGS">Savings Account</option>
            <option value="CURRENT">Current Account</option>
        </select>

        <button type="submit">Create Account</button>

    </form>

    <p>
        <a href="dashboard.jsp">Back to Dashboard</a>
    </p>

</div>

</body>
</html>
