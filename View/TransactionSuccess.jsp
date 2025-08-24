<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Transaction Successful</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/CSS/transaction-success.css">
</head>
<body>
    <div class="container">
        <h1><%= request.getAttribute("message") %></h1>
        
        <div class="buttons">
            <a class="btn" href="${pageContext.request.contextPath}/View/Transfer.jsp">💸 Make Another Transaction</a>
            <a class="btn" href="${pageContext.request.contextPath}/Home.jsp">🏠 Back to Dashboard</a>
        </div>
    </div>
</body>
</html>
