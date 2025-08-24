<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Transfer Money</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/CSS/transaction.css">
</head>
<body>
    <div class="container">
        <h1>Transfer Money</h1>
        <a href="${pageContext.request.contextPath}/auth?logout=true" class="logout">Logout</a>

        <% if(request.getAttribute("error") != null){ %>
            <p class="error"><%= request.getAttribute("error") %></p>
        <% } %>

        <form action="${pageContext.request.contextPath}/transaction" method="post">
            <label>Transaction Type:</label>
            <select name="type" required>
                <option value="">Select</option>
                <option value="DEBIT">Debit</option>
                <option value="CREDIT">Credit</option>
            </select><br><br>

            <label>Amount:</label>
            <input type="number" name="amount" step="0.01" required><br><br>

            <input type="submit" value="Submit">
        </form>

        <a href="${pageContext.request.contextPath}/transaction?history=true">View Passbook</a>
    </div>
</body>
</html>
