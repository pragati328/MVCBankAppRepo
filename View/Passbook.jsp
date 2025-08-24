<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.aurionpro.Model.Transaction" %>
<%@ page import="java.util.List" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%
    List<Transaction> transactions = (List<Transaction>) request.getAttribute("transactions");
    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Passbook</title>
    <link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/CSS/passbook.css">
    <style>
        body { font-family: Arial, sans-serif; background-color: #f5f5f5; margin: 20px; }
        .container { max-width: 800px; margin: auto; background: #fff; padding: 20px; border-radius: 8px; box-shadow: 0 0 10px rgba(0,0,0,0.1);}
        h1 { text-align: center; margin-bottom: 20px; color: #333; }
        table { width: 100%; border-collapse: collapse; margin-top: 10px; }
        th, td { border: 1px solid #ccc; padding: 10px; text-align: center; }
        th { background-color: #007BFF; color: white; }
        tr:nth-child(even) { background-color: #f2f2f2; }
    </style>
</head>
<body>
    <div class="container">
        <h1>Transaction History</h1>
        <table>
            <thead>
                <tr>
                    <th>Date & Time</th>
                    <th>Type</th>
                    <th>Amount</th>
                    <th>Note</th>
                </tr>
            </thead>
            <tbody>
                <% if(transactions != null && !transactions.isEmpty()) {
                    for(Transaction t : transactions) { %>
                        <tr>
                            <td><%= t.getTimestamp() != null ? sdf.format(t.getTimestamp()) : "-" %></td>
                            <td><%= t.getType() %></td>
                            <td><%= String.format("%.2f", t.getAmount()) %></td>
                            <td><%= t.getTransactionNote() != null ? t.getTransactionNote() : "-" %></td>
                        </tr>
                <% } } else { %>
                    <tr>
                        <td colspan="4">No transactions found.</td>
                    </tr>
                <% } %>
            </tbody>
        </table>
    </div>
</body>
</html>
