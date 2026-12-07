
<%@ page import="java.util.List" %>
<%@ page import="com.banking.model.Account" %>
<%@ page import="com.banking.model.Customer" %>

<%
    Customer customer = (Customer) session.getAttribute("customer");

    if (customer == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    List<Account> accounts =
        new com.banking.service.AccountService()
            .getAccountsByCustomerId(customer.getCustomerId());
%>

<!DOCTYPE html>
<html>
<head>
    <title>Withdraw Money</title>
</head>
<body>

    <h2>Withdraw Money</h2>

    <form action="<%= request.getContextPath() %>/withdraw"
          method="post">

        <label>Select Account:</label>

        <select name="accountId" required>
            <% for (Account account : accounts) { %>
                <% if ("ACTIVE".equals(account.getStatus())) { %>
                    <option value="<%= account.getAccountId() %>">
                        <%= account.getAccountNumber() %>
                        - <%= account.getAccountType() %>
                    </option>
                <% } %>
            <% } %>
        </select>

        <br><br>

        <label>Withdrawal Amount:</label>

        <input type="number" name="amount"
               min="0.01" step="0.01" required>

        <br><br>

        <button type="submit">Withdraw</button>

    </form>

    <br>
    <a href="dashboard.jsp">Back to Dashboard</a>

</body>
</html>
