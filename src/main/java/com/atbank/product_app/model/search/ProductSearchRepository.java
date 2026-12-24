package com.atbank.product_app.model.search;

import com.atbank.product_app.model.document.ProductDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import java.util.List;

public interface ProductSearchRepository extends ElasticsearchRepository<ProductDocument, String>
{
    List<ProductDocument> findByNameContaining(String name);

    List<ProductDocument> findByCategory(String category);

    List<ProductDocument> findAllByOrderByPriceDesc();

    List<ProductDocument> findByNameContainingAndCategoryOrderByPriceDesc(String name, String category);
}
