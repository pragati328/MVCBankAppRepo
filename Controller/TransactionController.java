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

@WebServlet("/transaction")
public class TransactionController extends HttpServlet {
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
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if(session == null || session.getAttribute("user") == null){
            response.sendRedirect(request.getContextPath() + "/View/Login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        String type = request.getParameter("type");   // Credit / Debit / Transfer
        double amount;
        String pin = request.getParameter("pin");

        // 🔐 PIN validation
        if(pin == null || !pin.equals(user.getPin())){
            request.setAttribute("error", "Invalid PIN!");
            request.getRequestDispatcher("/View/Transfer.jsp").forward(request, response);
            return;
        }

        // ✅ Validate amount
        try {
            amount = Double.parseDouble(request.getParameter("amount"));
            if(amount <= 0) throw new NumberFormatException("Amount must be positive");
        } catch(NumberFormatException e){
            request.setAttribute("error", "Enter a valid positive amount");
            request.getRequestDispatcher("/View/Transfer.jsp").forward(request, response);
            return;
        }

        try {
            if(type.equalsIgnoreCase("Transfer")){
                // Fund Transfer logic
                String toAccountNumber = request.getParameter("toAccount");
                String ifsc = request.getParameter("ifsc");

                try {
                    transactionService.transfer(user.getUserId(), toAccountNumber, ifsc, amount);
                } catch(IllegalArgumentException ex){
                    request.setAttribute("error", ex.getMessage());
                    request.getRequestDispatcher("/View/Transfer.jsp").forward(request, response);
                    return;
                }

            } else {
                // Debit validation
                if(type.equalsIgnoreCase("Withdrawal") && user.getBalance() < amount){
                    request.setAttribute("error", "Transaction failed: Insufficient balance");
                    request.getRequestDispatcher("/View/Transfer.jsp").forward(request, response);
                    return;
                }
                // Perform Debit / Credit
                transactionService.performTransaction(user.getUserId(), type, amount);
            }

            // ✅ Update session user balance
            User updatedUser = new UserDao(DBConnection.getConnection()).getUserById(user.getUserId());
            session.setAttribute("user", updatedUser);

            request.setAttribute("success", "Transaction successful! New Balance: " + updatedUser.getBalance());
            request.getRequestDispatcher("/View/Transfer.jsp").forward(request, response);

        } catch(SQLException e){
            request.setAttribute("error", "Transaction error: " + e.getMessage());
            request.getRequestDispatcher("/View/Transfer.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/View/Transfer.jsp").forward(request, response);
    }
}
