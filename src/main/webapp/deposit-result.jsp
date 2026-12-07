
<%@ page import="com.banking.model.Customer" %>

<%
    Customer customer = (Customer) session.getAttribute("customer");

    if (customer == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    String message = (String) request.getAttribute("message");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Deposit Result</title>
</head>
<body>

    <h2>Deposit Result</h2>

    <p><%= message != null ? message : "No result available." %></p>

    <a href="deposit.jsp">Deposit Again</a>

    <br><br>

    <a href="view-accounts">View Account Details</a>

    <br><br>

    <a href="dashboard.jsp">Back to Dashboard</a>

</body>
</html>
