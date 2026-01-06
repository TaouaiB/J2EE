package com.minishop.dao;

import com.minishop.model.User;

public interface UserDao {
    User findByEmail(String email);
}
