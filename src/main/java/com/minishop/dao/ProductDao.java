package com.minishop.dao;

import com.minishop.model.Product;

import java.util.List;

public interface ProductDao {
    List<Product> findAll();

    Product findById(long id);
}
