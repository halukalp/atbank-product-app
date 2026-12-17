package com.atbank.product_app.model.service;

import com.atbank.product_app.model.entity.Product;
import com.atbank.product_app.utility.Util;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class ProductService extends AbstractProductService
{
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

    @Override
    public List<Product> getAll()
    {
        return productRepository.findAll();
    }

    @Override
    public Product insert(Product entity)
    {
        try
        {
            return productRepository.save(entity);
        }
        catch (IllegalArgumentException | OptimisticLockingFailureException e)
        {
            Util.showGeneralExceptionInfo(e);
            return null;
        }
    }
}
