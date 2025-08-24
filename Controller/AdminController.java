package com.aurionpro.Controller;

import com.aurionpro.Model.User;
import com.aurionpro.Service.UserService;
import com.aurionpro.Dao.UserDao;
import com.aurionpro.Dao.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/admin")
public class AdminController extends HttpServlet {

    private UserService userService;

    @Override
    public void init() throws ServletException {
        try {
            Connection connection = DBConnection.getConnection();
            userService = new UserService(new UserDao(connection));
        } catch (SQLException e) {
            throw new ServletException("Database connection failed!", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("editForm".equals(action)) {
            try {
                int userId = Integer.parseInt(request.getParameter("id"));
                User user = userService.getUserById(userId);
                request.setAttribute("user", user);
                request.getRequestDispatcher("/View/EditUser.jsp").forward(request, response);
                return;
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }

        List<User> users = userService.getAllUsers();
        request.setAttribute("users", users);
        request.getRequestDispatcher("/View/AdminDashboard.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try {
            if ("delete".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                userService.deleteUser(id);

            } else if ("edit".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                String name = request.getParameter("name");
                String username = request.getParameter("username");
                String role = request.getParameter("role");

                // Fetch existing user to preserve balance and other fields
                User user = userService.getUserById(id);

                // Update only editable fields
                user.setName(name);
                user.setUsername(username);
                user.setRole(role);

                // Update user in database
                userService.updateUser(user);
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }

        response.sendRedirect(request.getContextPath() + "/admin");
    }
}
