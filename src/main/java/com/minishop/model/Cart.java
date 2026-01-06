package com.minishop.model;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    private final Map<Long, CartItem> items = new HashMap<>();

    public void addProduct(Product product, int qty) {
        if (product == null || qty <= 0) {
            return;
        }
        long productId = product.getId();
        CartItem existing = items.get(productId);
        if (existing == null) {
            items.put(productId, new CartItem(product, qty));
        } else {
            existing.setQuantity(existing.getQuantity() + qty);
        }
    }

    public void removeProduct(long productId) {
        items.remove(productId);
    }

    public int getTotalCents() {
        int total = 0;
        for (CartItem item : items.values()) {
            Product product = item.getProduct();
            if (product != null) {
                total += product.getPriceCents() * item.getQuantity();
            }
        }
        return total;
    }

    public Map<Long, CartItem> getItems() {
        return items;
    }
}
