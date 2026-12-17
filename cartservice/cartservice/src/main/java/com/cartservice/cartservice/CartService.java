package com.cartservice.cartservice;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {

    //  private final ProductRepository productRepository;
    private final ProductClient productClient;
    private final CartRepository cartitemRepository;
    //private final UserRepository userRepository;


    public boolean addToCart(String userId, CartItemRequest request) {


        Long parsedUserId = Long.valueOf(userId);
        Optional<ProductClientResponse> productopt = productClient.getProductById(request.getProductId());
        if (productopt.isEmpty())
            return false;

        ProductClientResponse product = productopt.get();
        //checking whether required quantity is available or not

        if (product.stockQuantity() < request.getQuantity())
            return false;

        //  Optional<User> userOpt=userRepository.findById(Long.valueOf(userId));
        //  if(userOpt.isEmpty())
        //     return false;

        //   User user=userOpt.get();

        Optional<CartItem> cartItemOptional = cartitemRepository.findByUserIdAndProductId(parsedUserId, request.getProductId());
        if (cartItemOptional.isPresent()) {
            CartItem cartItemExisting = cartItemOptional.get();

            //updating the quantity
            cartItemExisting.setQuantity(cartItemExisting.getQuantity() + request.getQuantity());
            cartItemExisting.setPrice(product.price().multiply(BigDecimal.valueOf(cartItemExisting.getQuantity())));
        } else {
            //create new cart item
            CartItem cartItem = new CartItem();
            cartItem.setUserId(parsedUserId);
            cartItem.setProductId(product.id());
            cartItem.setQuantity(request.getQuantity());
            cartItem.setPrice(product.price().multiply(BigDecimal.valueOf(request.getQuantity())));
            cartitemRepository.save(cartItem);

        }
        return true;
    }

    public boolean removeFromCart(String userId, Long productId) {
        Long parsedUserId = Long.valueOf(userId);

        //  Optional<Product> productopt = productRepository.findById(productId);
        //   if (productopt.isEmpty())
        //   return false;

        if (cartitemRepository.findByUserIdAndProductId(parsedUserId, productId).isEmpty()) {
            return false;
        }


        cartitemRepository.deleteByUserIdAndProductId(parsedUserId, productId);
        return true;


        //  return false;
    }

    public List<CartItem> fetchCart(String userid) {
        return cartitemRepository.findAllByUserId(Long.valueOf(userid));

    }

    public void clearCart(String userId) {
        cartitemRepository.deleteAllByUserId(Long.valueOf(userId));
    }
}
