package com.minishop.web.servlet.auth;

import com.minishop.config.AppConstants;
import com.minishop.dao.UserDao;
import com.minishop.dao.impl.UserDaoJdbc;
import com.minishop.model.User;
import com.minishop.service.AuthService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private AuthService authService;

    @Override
    public void init() {
        UserDao userDao = new UserDaoJdbc();
        authService = new AuthService(userDao);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/jsp/public/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        User user = authService.login(email, password);
        if (user != null) {
            req.getSession().setAttribute(AppConstants.AUTH_USER, user);
            resp.sendRedirect(req.getContextPath() + "/products");
        } else {
            req.setAttribute("error", "Invalid credentials");
            req.getRequestDispatcher("/WEB-INF/jsp/public/login.jsp").forward(req, resp);
        }
    }
}
