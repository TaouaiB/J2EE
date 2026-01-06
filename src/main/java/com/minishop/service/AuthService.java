package com.minishop.service;

import com.minishop.dao.UserDao;
import com.minishop.model.User;
import com.minishop.util.PasswordUtil;

public class AuthService {
    private final UserDao userDao;

    public AuthService(UserDao userDao) {
        this.userDao = userDao;
    }

    public User login(String email, String passwordPlain) {
        if (isBlank(email) || isBlank(passwordPlain)) {
            return null;
        }
        User user = userDao.findByEmail(email);
        if (user == null) {
            return null;
        }
        String hashed = PasswordUtil.sha256(passwordPlain);
        if (hashed == null) {
            return null;
        }
        return hashed.equals(user.getPasswordHash()) ? user : null;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
