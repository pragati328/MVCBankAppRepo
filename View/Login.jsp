<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login</title>
    <!-- Link to CSS folder -->
    <link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/CSS/login.css">
</head>
<body>
    <div class="login-container">
        <h2>Login</h2>
        <form action="<%=request.getContextPath()%>/auth" method="post">
            <label>Username:</label>
            <input type="text" name="username" required><br><br>

            <label>Password:</label>
            <input type="password" name="password" required><br><br>

            <label>User Type:</label>
            <select name="role" required>
                <option value="">Select</option>
                <option value="ADMIN">Admin</option>
                <option value="CUSTOMER">Customer</option>
            </select><br><br>

            <input type="submit" value="Login">
        </form>

        <% if(request.getParameter("error") != null){ %>
            <p class="error"><%= request.getParameter("error") %></p>
        <% } %>

        <% if(request.getParameter("message") != null){ %>
            <p class="success"><%= request.getParameter("message") %></p>
        <% } %>
    </div>
</body>
</html>
