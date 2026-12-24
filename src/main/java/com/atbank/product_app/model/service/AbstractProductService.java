package com.atbank.product_app.model.service;

import com.atbank.product_app.model.document.ProductDocument;
import com.atbank.product_app.model.entity.Product;
import com.atbank.product_app.model.repository.ProductRepository;
import com.atbank.product_app.model.search.ProductSearchRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public abstract class AbstractProductService implements EntityService<Product, Integer>
{
    @Autowired
    protected ProductSearchRepository productSearchRepository;

    @Autowired
    protected ProductRepository productRepository;

    // Elasticsearch arama metotlari
    public abstract List<ProductDocument> searchByNameAndCategoryOrderByPriceDesc(String name, String category);

    public abstract List<ProductDocument> searchByName(String name);



    public abstract List<Product> findAllByOrderByPriceDesc();

    // SELECT * FROM PRODUCTS WHERE PRICE >= ?;
    public abstract List<Product> findAllByPriceGreaterThanEqual(Double price);

    // SELECT * FROM PRODUCTS WHERE PRICE < ?;
    public abstract  List<Product> findAllByPriceLessThan(Double price);
}
