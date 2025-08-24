<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.aurionpro.Model.User" %>
<%@ page import="java.util.List" %>
<%
    List<User> users = (List<User>) request.getAttribute("users");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard</title>
    <link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/CSS/admin.css">
</head>
<body>
    <div class="container">
        <h1>Welcome, Admin</h1>
        <a href="<%=request.getContextPath()%>/auth?logout=true" class="logout">Logout</a>

        <h2>User List</h2>
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Username</th>
                    <th>Role</th>
                    <th>Balance</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <% if(users != null) {
                    for(User user : users) { %>
                    <tr>
                        <td><%= user.getUserId() %></td>
                        <td><%= user.getName() %></td>
                        <td><%= user.getUsername() %></td>
                        <td><%= user.getRole() %></td>
                        <td><%= user.getBalance() %></td>
                        <td>
                            <!-- Edit Button -->
                            <form action="<%=request.getContextPath()%>/admin" method="get" style="display:inline;">
                                <input type="hidden" name="action" value="editForm">
                                <input type="hidden" name="id" value="<%= user.getUserId() %>">
                                <input type="submit" value="Edit">
                            </form>

                            <!-- Delete Button -->
                            <form action="<%=request.getContextPath()%>/admin" method="post" style="display:inline;">
                                <input type="hidden" name="id" value="<%= user.getUserId() %>">
                                <input type="hidden" name="action" value="delete">
                                <input type="submit" value="Delete" onclick="return confirm('Are you sure?');">
                            </form>
                        </td>
                    </tr>
                <% } } else { %>
                    <tr>
                        <td colspan="6">No users found</td>
                    </tr>
                <% } %>
            </tbody>
        </table>
    </div>
</body>
</html>
