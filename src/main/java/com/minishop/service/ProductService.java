package com.minishop.service;

import com.minishop.dao.ProductDao;
import com.minishop.model.Product;

import java.util.List;

public class ProductService {
    private final ProductDao productDao;

    public ProductService(ProductDao productDao) {
        this.productDao = productDao;
    }

    public List<Product> getAllProducts() {
        return productDao.findAll();
    }

    public Product getProductById(long id) {
        return productDao.findById(id);
    }
}
