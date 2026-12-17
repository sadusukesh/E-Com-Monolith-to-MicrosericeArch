package com.cartservice.cartservice;




import java.math.BigDecimal;

public record ProductClientResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        Integer stockQuantity
) {}


