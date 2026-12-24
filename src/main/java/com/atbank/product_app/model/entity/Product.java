package com.atbank.product_app.model.entity;

import lombok.Data;

import javax.persistence.*;
import java.util.Date;

@Data
@SequenceGenerator(name = "PRODUCTS_SEQUENCE", sequenceName = "ATBANK_PRODUCTS_SEQ", initialValue = 1, allocationSize = 1)
@Table(name = "PRODUCTS")
@Entity
public class Product
{

    @GeneratedValue(strategy = GenerationType.IDENTITY, generator = "PRODUCTS_SEQUENCE")
    @Column(name = "PRODUCT_ID")
    @Id
    private Integer productId;

    private String name;

    private String category;

    private Double price;

    private Date created = new Date();


//    @Override
//    public int compareTo(Product product)
//    {
//        if(price > product.getPrice())
//        {
//            return -1;
//        }
//        else if(price < product.getPrice())
//        {
//            return 1;
//        }
//        else
//        {
//            return created.compareTo(product.getCreated());
//        }
//    }
}
