
<%@ page import="java.util.List" %>
<%@ page import="com.banking.model.Transaction" %>
<%@ page import="com.banking.model.Customer" %>

<%
    Customer customer = (Customer) session.getAttribute("customer");

    if (customer == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    List<Transaction> transactions =
            (List<Transaction>) request.getAttribute("transactions");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Transaction History</title>
</head>
<body>

    <h2>My Transaction History</h2>

    <% if (transactions == null || transactions.isEmpty()) { %>

        <p>No transactions found.</p>

    <% } else { %>

        <table border="1" cellpadding="10">
            <tr>
                <th>Transaction ID</th>
                <th>Account ID</th>
                <th>Transaction Type</th>
                <th>Amount</th>
                <th>Date</th>
            </tr>

            <% for (Transaction transaction : transactions) { %>

                <tr>
                    <td><%= transaction.getTransactionId() %></td>
                    <td><%= transaction.getAccountId() %></td>
                    <td><%= transaction.getTransactionType() %></td>
                    <td>₹<%= transaction.getAmount() %></td>
                    <td><%= transaction.getTransactionDate() %></td>
                </tr>

            <% } %>

        </table>

    <% } %>

    <br>
    <a href="dashboard.jsp">Back to Dashboard</a>

</body>
</html>
