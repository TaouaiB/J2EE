package com.minishop.web.servlet.cart;

import com.minishop.dao.ProductDao;
import com.minishop.dao.impl.ProductDaoJdbc;
import com.minishop.model.Cart;
import com.minishop.service.CartService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/app/cart")
public class CartViewServlet extends HttpServlet {
    private CartService cartService;

    @Override
    public void init() {
        ProductDao productDao = new ProductDaoJdbc();
        cartService = new CartService(productDao);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Cart cart = cartService.getOrCreateCart(req.getSession());
        req.setAttribute("cart", cart);
        req.getRequestDispatcher("/WEB-INF/jsp/app/cart.jsp").forward(req, resp);
    }
}
