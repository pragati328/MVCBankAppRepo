package com.aurionpro.Controller;

import com.aurionpro.Model.User;
import com.aurionpro.Service.AuthService;
import com.aurionpro.Dao.UserDao;
import com.aurionpro.Dao.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet("/auth")
public class AuthController extends HttpServlet {

    private AuthService authService;

    @Override
    public void init() throws ServletException {
        try {
            Connection connection = DBConnection.getConnection();
            authService = new AuthService(new UserDao(connection));
        } catch (SQLException e) {
            throw new ServletException("Database connection failed!", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        User user = authService.login(username, password, role);

        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user);

            if ("ADMIN".equalsIgnoreCase(user.getRole())) {
                response.sendRedirect(request.getContextPath() + "/admin");
            } else {
                response.sendRedirect(request.getContextPath() + "/customer");
            }
        } else {
            response.sendRedirect(request.getContextPath() + "/View/Login.jsp?error=Invalid+credentials+or+role");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        HttpSession session = request.getSession(false);
        if (session != null) session.invalidate();
        response.sendRedirect(request.getContextPath() + "/View/Login.jsp?message=Logged+out+successfully");
    }
}
