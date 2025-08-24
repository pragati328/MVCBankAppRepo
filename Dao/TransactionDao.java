package com.aurionpro.Dao;

import com.aurionpro.Model.Transaction;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDao {
    private Connection connection;

    public TransactionDao(Connection connection) {
        this.connection = connection;
    }

    // Save transaction
    public boolean save(Transaction transaction) throws SQLException {
        String updateBalanceQuery = transaction.getType().equalsIgnoreCase("CREDIT")
                ? "UPDATE users SET balance = balance + ? WHERE userId = ?"
                : "UPDATE users SET balance = balance - ? WHERE userId = ? AND balance >= ?";

        String insertTransactionQuery = 
                "INSERT INTO transactions (userId, recipientId, type, amount, transactionNote, timestamp) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement updateStmt = connection.prepareStatement(updateBalanceQuery);
             PreparedStatement insertStmt = connection.prepareStatement(insertTransactionQuery)) {

            connection.setAutoCommit(false);

            // Update balance
            updateStmt.setDouble(1, transaction.getAmount());
            updateStmt.setInt(2, transaction.getUserId());
            if ("DEBIT".equalsIgnoreCase(transaction.getType()) || "TRANSFER".equalsIgnoreCase(transaction.getType())) {
                updateStmt.setDouble(3, transaction.getAmount());
            }
            int rowsUpdated = updateStmt.executeUpdate();
            if (rowsUpdated == 0) {
                connection.rollback();
                throw new SQLException("Transaction failed: insufficient balance or user not found.");
            }

            // Insert transaction record
            insertStmt.setInt(1, transaction.getUserId());
            if (transaction.getRecipientId() != null) {
                insertStmt.setInt(2, transaction.getRecipientId());
            } else {
                insertStmt.setNull(2, Types.INTEGER);
            }
            insertStmt.setString(3, transaction.getType());
            insertStmt.setDouble(4, transaction.getAmount());
            insertStmt.setString(5, transaction.getTransactionNote());
            insertStmt.setTimestamp(6, transaction.getTimestamp());
            insertStmt.executeUpdate();

            connection.commit();
            return true;

        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    // Fetch transactions for a specific user
    public List<Transaction> findByUserId(int userId) throws SQLException {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE userId = ? OR recipientId = ? ORDER BY timestamp DESC";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            stmt.setInt(2, userId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                transactions.add(new Transaction(
                        rs.getInt("transactionId"),
                        rs.getInt("userId"),
                        rs.getObject("recipientId") != null ? rs.getInt("recipientId") : null,
                        rs.getString("type"),
                        rs.getDouble("amount"),
                        rs.getString("transactionNote"),
                        rs.getTimestamp("timestamp")
                ));
            }
        }
        return transactions;
    }

    // Fetch all transactions (admin view)
    public List<Transaction> findAll() throws SQLException {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions ORDER BY timestamp DESC";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                transactions.add(new Transaction(
                        rs.getInt("transactionId"),
                        rs.getInt("userId"),
                        rs.getObject("recipientId") != null ? rs.getInt("recipientId") : null,
                        rs.getString("type"),
                        rs.getDouble("amount"),
                        rs.getString("transactionNote"),
                        rs.getTimestamp("timestamp")
                ));
            }
        }
        return transactions;
    }
}
