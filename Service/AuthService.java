package com.aurionpro.Service;

import com.aurionpro.Dao.UserDao;
import com.aurionpro.Model.User;

public class AuthService {

    private UserDao userDao;

    public AuthService(UserDao userDao) {
        this.userDao = userDao;
    }

    // Login using username, password, and role
    public User login(String username, String password, String role) {
        return userDao.login(username, password, role);
    }
}
