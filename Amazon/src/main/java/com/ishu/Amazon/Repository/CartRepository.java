package com.ishu.Amazon.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ishu.Amazon.model.CartItem;
import java.util.*;
public interface CartRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByUserId(Long userId);
    CartItem findByUserIdAndProductId(Long userId, Long productId);

}