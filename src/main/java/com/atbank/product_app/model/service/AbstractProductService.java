package com.atbank.product_app.model.service;

import com.atbank.product_app.model.entity.Product;
import com.atbank.product_app.model.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public abstract class AbstractProductService implements EntityService<Product, Integer>
{
    @Autowired
    protected ProductRepository productRepository;

    public abstract List<Product> findAllByOrderByPriceDesc();

    // SELECT * FROM PRODUCTS WHERE PRICE >= ?;
    public abstract List<Product> findAllByPriceGreaterThanEqual(Double price);

    // SELECT * FROM PRODUCTS WHERE PRICE < ?;
    public abstract  List<Product> findAllByPriceLessThan(Double price);
}
