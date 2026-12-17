package com.cartservice.cartservice;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Transactional
public class CartController {

    private final CartService cartService;
    @PostMapping
    public ResponseEntity<String> addToCart(
            @RequestHeader("X-User_Id") String userId, @RequestBody CartItemRequest request){

        if( !cartService.addToCart(userId,request))
            return ResponseEntity.badRequest().body("Product out of stock or user not found or product not found");
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
    @DeleteMapping("items/{productId}")
    public ResponseEntity<Void> removeFromCart(@RequestHeader("X-User_Id") String userId,@PathVariable Long productId){
        boolean result= cartService.removeFromCart(userId,productId);
        return result ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<CartItem>> fetchCart(@RequestHeader("X-User_Id") String userId){
        // CartItem cart= cartService.fetchCart(userId);



        return  ResponseEntity.ok(cartService.fetchCart(userId));
    }

}
