package com.product_service.ProductService;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product,Long>{
     @Query("SELECT p FROM products p WHERE p.stockQuantity>0 AND LOWER(p.name) LIKE LOWER(CONCAT('%',:keyword ,'%'))")
    List<Product> searchProduct(@Param("keyword") String keyword);
}
