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

@WebServlet("/customer")
public class CustomerController extends HttpServlet {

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

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/View/Login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        request.setAttribute("user", user);
        request.getRequestDispatcher("/View/CustomerDashboard.jsp").forward(request, response);
    }
}
