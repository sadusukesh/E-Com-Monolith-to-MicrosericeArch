package com.cartservice.cartservice;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CartItemResponse
{

    private Long productId;
    private Integer userId;
    private Integer stockquantity;
    private BigDecimal price;
}
