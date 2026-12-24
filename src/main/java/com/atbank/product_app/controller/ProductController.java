package com.atbank.product_app.controller;

import com.atbank.product_app.model.document.ProductDocument;
import com.atbank.product_app.model.entity.Product;
import com.atbank.product_app.model.service.AbstractProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;

@RequestMapping("api/product")
@RestController
public class ProductController
{
    /*
        DI (dependency injection'in) saglikli bir sekilde kurulmasi,
        DIP (dependency inversion principle) ile birliktedir.

        Buradaki @Autowired unsur, ProductService (somut yapi) ile degil,
        onun soyut atasi AbstractProductService tipinde tanimlanmalidir.

        Buradaki @Autowired unsur, EntityService tipinde de tanimlanabilir.
        Bu da DIP'e uygun. Ancak bu durumda, AbstractProductService icindeki metotlarin
        cagrimi icin down-casting ile ugrasilmasi gerekir.
     */
    @Autowired
    private AbstractProductService productService;


    /*
       or:

       GET /api/product/search?q=kredi
       (ada göre arama)

       GET /api/product/search?q=kredi&category=Bireysel
       (ada ve kategoriye göre arama, fiyata göre azalan sıralı)

    */
    @GetMapping("search")
    public ResponseEntity<Object> search(
            @RequestParam(name = "q") String query,
            @RequestParam(name = "category", required = false) String category)
    {
        List<ProductDocument> results = (category != null && !category.trim().isEmpty())
                ? productService.searchByNameAndCategoryOrderByPriceDesc(query, category)
                : productService.searchByName(query);

        return !results.isEmpty()
                ? ResponseEntity.ok(results)
                : new ResponseEntity<>("Matching products not found in Elasticsearch", HttpStatus.NOT_FOUND);
    }

    @GetMapping("price")
    public ResponseEntity<Object> getAllOrderByPrice()
    {
        List<Product> productList = productService.findAllByOrderByPriceDesc();

        return !productList.isEmpty()
                ? ResponseEntity.ok(productList)
                : new ResponseEntity<>("Product list is empty", HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String>  deleteById(@PathVariable(name = "id") Integer productId)
    {
        Product product = productService.findById(productId);

        if(product != null)
        {
            productService.deleteById(productId);
            return ResponseEntity.ok("Product ID " + productId + " has been deleted.");
        }
        else
        {
            return new ResponseEntity<>("Product is not found", HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("{id}")
    public ResponseEntity<Object>  findById(@PathVariable(name = "id") Integer id)
    {
        Product product = productService.findById(id);

        return product != null
                ? ResponseEntity.ok(product)
                : new ResponseEntity<>("Product is not found", HttpStatus.NOT_FOUND);
    }


    @GetMapping
    public ResponseEntity<Object> getAll()
    {
        List<Product> productList = productService.getAll();

        return !productList.isEmpty()
                ? ResponseEntity.ok(productList)
                : new ResponseEntity<>("Product list is empty", HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<Object> save(@RequestBody Product product)
    {
        Product savedProduct = productService.insert(product);

        return savedProduct != null
                ? new ResponseEntity<>(savedProduct, HttpStatus.OK)
                : new ResponseEntity<>("Product is null", HttpStatus.OK);
    }
}

