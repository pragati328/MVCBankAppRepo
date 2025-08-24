package com.aurionpro.Service;

import com.aurionpro.Dao.TransactionDao;
import com.aurionpro.Dao.UserDao;
import com.aurionpro.Model.Transaction;
import com.aurionpro.Model.User;
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

public class TransactionService {
    private TransactionDao transactionDao;
    private UserDao userDao;

    public TransactionService(TransactionDao transactionDao, UserDao userDao) {
        this.transactionDao = transactionDao;
        this.userDao = userDao;
    }

    // Deposit or Withdrawal
    public boolean performTransaction(int userId, String type, double amount) throws SQLException {
        User user = userDao.getUserById(userId);
        if (user == null) throw new IllegalArgumentException("User not found.");

        if ("Withdrawal".equalsIgnoreCase(type) && user.getBalance() < amount) {
            throw new IllegalArgumentException("Insufficient balance.");
        }

        Transaction transaction = new Transaction();
        transaction.setUserId(userId);
        transaction.setType(type.equalsIgnoreCase("Deposit") ? "CREDIT" : "DEBIT");
        transaction.setAmount(amount);
        transaction.setTimestamp(new java.sql.Timestamp(System.currentTimeMillis()));
        transaction.setTransactionNote(type);

        boolean result = transactionDao.save(transaction);
        if (result) {
            if ("Deposit".equalsIgnoreCase(type)) user.setBalance(user.getBalance() + amount);
            else user.setBalance(user.getBalance() - amount);
            userDao.updateUserBalance(user);
        }
        return result;
    }

    // Transfer
    public boolean transfer(int fromUserId, String toAccountNumber, String ifsc, double amount) throws SQLException {
        User fromUser = userDao.getUserById(fromUserId);
        User toUser = userDao.getUserByAccountNumber(toAccountNumber);

        if (toUser == null) throw new IllegalArgumentException("Recipient account does not exist.");
        if (!toUser.getIfscCode().equals(ifsc)) throw new IllegalArgumentException("IFSC code mismatch.");
        if (fromUser.getBalance() < amount) throw new IllegalArgumentException("Insufficient balance.");

        performTransaction(fromUserId, "Withdrawal", amount);
        performTransaction(toUser.getUserId(), "Deposit", amount);

        // Record transfer transaction
        Transaction transferTransaction = new Transaction();
        transferTransaction.setUserId(fromUserId);
        transferTransaction.setRecipientId(toUser.getUserId());
        transferTransaction.setType("TRANSFER");
        transferTransaction.setAmount(amount);
        transferTransaction.setTransactionNote("Transfer to " + toAccountNumber);
        transferTransaction.setTimestamp(new java.sql.Timestamp(System.currentTimeMillis()));
        transactionDao.save(transferTransaction);

        return true;
    }

    public List<Transaction> getTransactionsByUserId(int userId) throws SQLException {
        List<Transaction> transactions = transactionDao.findByUserId(userId);
        return transactions != null ? transactions : Collections.emptyList();
    }

    public List<Transaction> getAllTransactions() throws SQLException {
        List<Transaction> transactions = transactionDao.findAll();
        return transactions != null ? transactions : Collections.emptyList();
    }
}
