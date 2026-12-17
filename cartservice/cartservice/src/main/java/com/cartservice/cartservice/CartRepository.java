package com.cartservice.cartservice;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartRepository extends JpaRepository<CartItem,Long> {

  Optional<CartItem> findByUserIdAndProductId(Long userId,Long productId);
  List<CartItem> findAllByUserId(Long userId);
  void deleteByUserIdAndProductId(Long userId,Long productId);
  void deleteAllByUserId(Long userId);
}
