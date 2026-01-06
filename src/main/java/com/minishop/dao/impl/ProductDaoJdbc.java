package com.minishop.dao.impl;

import com.minishop.config.DbConfig;
import com.minishop.dao.ProductDao;
import com.minishop.model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDaoJdbc implements ProductDao {
    @Override
    public List<Product> findAll() {
        String sql = "SELECT id, name, description, price_cents, stock FROM products ORDER BY id";
        List<Product> products = new ArrayList<>();
        try (Connection conn = DbConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                products.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to query products", e);
        }
        return products;
    }

    @Override
    public Product findById(long id) {
        String sql = "SELECT id, name, description, price_cents, stock FROM products WHERE id = ?";
        try (Connection conn = DbConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to query product by id", e);
        }
        return null;
    }

    private Product mapRow(ResultSet rs) throws SQLException {
        Product product = new Product();
        product.setId(rs.getLong("id"));
        product.setName(rs.getString("name"));
        product.setDescription(rs.getString("description"));
        product.setPriceCents(rs.getInt("price_cents"));
        product.setStock(rs.getInt("stock"));
        return product;
    }
}
