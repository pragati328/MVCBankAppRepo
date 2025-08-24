package com.aurionpro.Controller;

import com.aurionpro.Model.User;
import com.aurionpro.Service.TransactionService;
import com.aurionpro.Dao.TransactionDao;
import com.aurionpro.Dao.UserDao;
import com.aurionpro.Dao.DBConnection;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import com.aurionpro.Model.Transaction;

@WebServlet("/passbook")
public class PassbookController extends HttpServlet {
    private TransactionService transactionService;

    @Override
    public void init() throws ServletException {
        try {
            Connection connection = DBConnection.getConnection();
            transactionService = new TransactionService(new TransactionDao(connection), new UserDao(connection));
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
        try {
            // Fetch transactions for the logged-in user
            List<Transaction> transactions = transactionService.getTransactionsByUserId(user.getUserId());

            System.out.println("Transactions fetched: " + transactions.size()); // Debug
            request.setAttribute("transactions", transactions);
            request.getRequestDispatcher("/View/Passbook.jsp").forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace(); // Debug
            request.setAttribute("error", "Could not fetch transactions: " + e.getMessage());
            request.getRequestDispatcher("/View/Passbook.jsp").forward(request, response);
        }
    }
}

