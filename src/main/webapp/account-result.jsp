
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

    String message = (String) request.getAttribute("message");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Account Creation Result</title>
</head>
<body>

    <h2>Banking Management System</h2>

    <h3><%= message == null ? "" : message %></h3>

    <a href="create-account.jsp">Create Another Account</a>

    <br><br>

    <a href="dashboard.jsp">Back to Dashboard</a>

</body>
</html>
