package com.atbank.product_app.model.repository;

import com.atbank.product_app.model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer>
{
    // SELECT * FROM PRODUCTS ORDER BY PRICE DESC;
    List<Product> findAllByOrderByPriceDesc();

    // SELECT * FROM PRODUCTS WHERE PRICE >= ?;
    List<Product> findAllByPriceGreaterThanEqual(Double price);

    // SELECT * FROM PRODUCTS WHERE PRICE < ?;
    List<Product> findAllByPriceLessThan(Double price);
}
