package com.minishop.web.servlet.cart;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.minishop.dao.ProductDao;
import com.minishop.dao.impl.ProductDaoJdbc;
import com.minishop.service.CartService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/app/cart/merge")
public class CartMergeServlet extends HttpServlet {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private CartService cartService;

    @Override
    public void init() {
        ProductDao productDao = new ProductDaoJdbc();
        cartService = new CartService(productDao);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        CartItemPayload[] items = readItems(req);
        if (items != null) {
            for (CartItemPayload item : items) {
                if (item != null) {
                    cartService.addToCart(session, item.productId, item.quantity);
                }
            }
        }
        resp.setContentType("application/json");
        resp.getWriter().write("{\"status\":\"OK\"}");
    }

    private CartItemPayload[] readItems(HttpServletRequest req) throws IOException {
        try {
            return objectMapper.readValue(req.getInputStream(), CartItemPayload[].class);
        } catch (IOException e) {
            return null;
        }
    }

    private static class CartItemPayload {
        public long productId;
        public int quantity;
    }
}
