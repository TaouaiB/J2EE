package com.minishop.web.servlet.cart;

import com.minishop.dao.ProductDao;
import com.minishop.dao.impl.ProductDaoJdbc;
import com.minishop.service.CartService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/app/cart/remove")
public class CartRemoveServlet extends HttpServlet {
    private CartService cartService;

    @Override
    public void init() {
        ProductDao productDao = new ProductDaoJdbc();
        cartService = new CartService(productDao);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        long productId = parseLong(req.getParameter("productId"));
        cartService.removeFromCart(req.getSession(), productId);
        resp.sendRedirect(req.getContextPath() + "/app/cart");
    }

    private long parseLong(String value) {
        try {
            return Long.parseLong(value);
        } catch (NumberFormatException e) {
            return 0L;
        }
    }
}
