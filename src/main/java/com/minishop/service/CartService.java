package com.minishop.service;

import com.minishop.config.AppConstants;
import com.minishop.dao.ProductDao;
import com.minishop.model.Cart;
import com.minishop.model.Product;

import jakarta.servlet.http.HttpSession;

public class CartService {
    private final ProductDao productDao;

    public CartService(ProductDao productDao) {
        this.productDao = productDao;
    }

    public Cart getOrCreateCart(HttpSession session) {
        Cart cart = (Cart) session.getAttribute(AppConstants.CART);
        if (cart == null) {
            cart = new Cart();
            session.setAttribute(AppConstants.CART, cart);
        }
        return cart;
    }

    public void addToCart(HttpSession session, long productId, int qty) {
        if (qty <= 0) {
            qty = 1;
        }
        Product product = productDao.findById(productId);
        if (product == null) {
            return;
        }
        Cart cart = getOrCreateCart(session);
        cart.addProduct(product, qty);
    }

    public void removeFromCart(HttpSession session, long productId) {
        Cart cart = getOrCreateCart(session);
        cart.removeProduct(productId);
    }
}
