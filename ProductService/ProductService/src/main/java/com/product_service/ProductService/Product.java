package com.product_service.ProductService;

import java.math.BigDecimal;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
@Data
@NoArgsConstructor
@Entity(name = "products")

public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private  String description;
    private BigDecimal price;
    private Integer stockQuantity;
    //test
}
