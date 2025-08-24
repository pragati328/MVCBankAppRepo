package com.aurionpro.Service;

import com.aurionpro.Model.User;
import com.aurionpro.Dao.UserDao;
import java.util.List;

public class UserService {

    private final UserDao userDao;

    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    // Fetch all users
    public List<User> getAllUsers() {
        return userDao.getAllUsers();
    }

    // Fetch user by ID
    public User getUserById(int userId) {
        return userDao.getUserById(userId);
    }

    // Delete a user
    public void deleteUser(int userId) {
        userDao.deleteUser(userId);
    }

    // Update user info (name, username, role, balance)
    public boolean updateUser(User user) {
        return userDao.updateUser(user);
    }

    // Update only balance
    public boolean updateUserBalance(User user) {
        return userDao.updateUserBalance(user);
    }

    // Update only PIN
    public boolean updateUserPin(int userId, String newPin) {
        return userDao.updateUserPin(userId, newPin);
    }

    // Optional: login method
    public User login(String username, String password, String role) {
        return userDao.login(username, password, role);
    }
}
