package com.product_service.ProductService;

import java.math.BigDecimal;

import lombok.Data;
@Data
public class ProductRequest {
       private String name;
    private  String description;
    private BigDecimal price;
    
    private Integer stockQuantity;
}
