<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.aurionpro.Model.User" %>
<%
    User user = (User) request.getAttribute("user");
%>
<html>
<head>
    <title>Edit User</title>
    <link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/CSS/edituser.css">
</head>
<body>
<div class="container">
    <div class="form-box">
        <h2>Edit User</h2>
        <form action="<%=request.getContextPath()%>/admin" method="post">
            <input type="hidden" name="action" value="edit"/>
            <input type="hidden" name="id" value="<%= user.getUserId() %>"/>

            <div class="form-group">
                <label>Name:</label>
                <input type="text" name="name" value="<%= user.getName() %>" required/>
            </div>

            <div class="form-group">
                <label>Username:</label>
                <input type="text" name="username" value="<%= user.getUsername() %>" required/>
            </div>

            <div class="form-group">
                <label>Role:</label>
                <select name="role" required>
                    <option value="admin" <%= "admin".equals(user.getRole()) ? "selected" : "" %>>Admin</option>
                    <option value="user" <%= "user".equals(user.getRole()) ? "selected" : "" %>>User</option>
                </select>
            </div>

            <div class="form-group">
                <label>Balance (not editable):</label>
                <input type="text" name="balance" value="<%= user.getBalance() %>" readonly/>
            </div>

            <button type="submit" class="btn">Update User</button>
        </form>
        <a href="<%=request.getContextPath()%>/admin" class="back-link">← Back to Dashboard</a>
    </div>
</div>
</body>
</html>
