package com.atbank.product_app.model.service;

import com.atbank.product_app.model.document.ProductDocument;
import com.atbank.product_app.model.entity.Product;
import com.atbank.product_app.utility.Util;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService extends AbstractProductService
{
    @Override
    public List<ProductDocument> searchByNameAndCategoryOrderByPriceDesc(String name, String category)
    {
        try
        {
            return productSearchRepository.findByNameContainingAndCategoryOrderByPriceDesc(name, category);
        }
        catch (Exception e)
        {
            Util.showGeneralExceptionInfo(e);
            return null;
        }
    }

    @Override
    public List<ProductDocument> searchByName(String name)
    {
        try
        {
            return productSearchRepository.findByNameContaining(name);
        }
        catch (Exception e)
        {
            Util.showGeneralExceptionInfo(e);
            return null;
        }
    }

    @Override
    public List<Product> findAllByOrderByPriceDesc()
    {
        try
        {
            return productRepository.findAllByOrderByPriceDesc();
        }
        catch (Exception e)
        {
            Util.showGeneralExceptionInfo(e);
            return null;
        }
    }

    @Override
    public List<Product> findAllByPriceGreaterThanEqual(Double price)
    {
        try
        {
            return productRepository.findAllByPriceGreaterThanEqual(price);
        }
        catch (Exception e)
        {
            Util.showGeneralExceptionInfo(e);
            return null;
        }
    }

    @Override
    public List<Product> findAllByPriceLessThan(Double price)
    {
        try
        {
            return productRepository.findAllByPriceLessThan(price);
        }
        catch (Exception e)
        {
            Util.showGeneralExceptionInfo(e);
            return null;
        }
    }

    @Override
    public void deleteById(Integer id)
    {
        try
        {
            productSearchRepository.deleteById(String.valueOf(id));
            productRepository.deleteById(id);
        }
        catch (IllegalArgumentException e)
        {
            Util.showGeneralExceptionInfo(e);
        }
    }

    @Override
    public Product findById(Integer id)
    {
        try
        {
            return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Entity not found"));
        }
        catch (IllegalArgumentException | NullPointerException e)
        {
            Util.showGeneralExceptionInfo(e);
            return null;
        }
    }

    private ProductDocument toDocument(Product product)
    {
        return ProductDocument.builder()
                .productId(product.getProductId() != null ? String.valueOf(product.getProductId()) : null)
                .name(product.getName())
                .category(product.getCategory())
                .price(product.getPrice())
                .created(product.getCreated())
                .build();
    }
    private void initDoc(List<Product> products)
    {
        if(!productSearchRepository.findAll().iterator().hasNext())
        {
            List<ProductDocument> documents = new ArrayList<>();

            for (Product product : products)
            {
                if (product.getProductId() != null)
                {
                    documents.add(toDocument(product));
                }
            }

            productSearchRepository.saveAll(documents);
        }

    }
    @Override
    public List<Product> getAll()
    {
        //initDoc(productRepository.findAll());

        return productRepository.findAll();
    }

    @Override
    public Product insert(Product entity)
    {
        try
        {
            com.atbank.product_app.model.entity.Product savedProduct = productRepository.save(entity);
            productSearchRepository.save(toDocument(savedProduct));
            return savedProduct;
        }
        catch (IllegalArgumentException | OptimisticLockingFailureException e)
        {
            Util.showGeneralExceptionInfo(e);
            return null;
        }
    }
}
