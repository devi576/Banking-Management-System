
<%@ page import="java.util.List" %>
<%@ page import="com.banking.model.Account" %>

<%
    if (session.getAttribute("customer") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    List<Account> accounts =
        (List<Account>) request.getAttribute("accounts");
%>

<!DOCTYPE html>
<html>
<head>
    <title>View Bank Accounts</title>
</head>
<body>

    <h2>My Bank Accounts</h2>

    <% if (accounts == null || accounts.isEmpty()) { %>

        <p>You don't have any bank accounts yet.</p>

    <% } else { %>

        <table border="1" cellpadding="10">
            <tr>
                <th>Account Number</th>
                <th>Account Type</th>
                <th>Balance</th>
                <th>Status</th>
            </tr>

            <% for (Account account : accounts) { %>
                <tr>
                    <td><%= account.getAccountNumber() %></td>
                    <td><%= account.getAccountType() %></td>
                    <td><%= account.getBalance() %></td>
                    <td><%= account.getStatus() %></td>
                </tr>
            <% } %>

        </table>

    <% } %>

    <br>
    <a href="dashboard.jsp">Back to Dashboard</a>

</body>
</html>
