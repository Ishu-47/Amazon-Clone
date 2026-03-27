package com.ishu.Amazon.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ishu.Amazon.Repository.CartRepository;
import com.ishu.Amazon.Repository.ProductRepository;
import com.ishu.Amazon.Repository.UserRepository;
import com.ishu.Amazon.dto.CartResponse;
import com.ishu.Amazon.dto.CartItemDTO;
import com.ishu.Amazon.model.CartItem;
import com.ishu.Amazon.model.Product;
import com.ishu.Amazon.model.User;

import jakarta.transaction.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
public class CartService {
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ProductRepository productRepository;

    public String addToCart(Long userId, Long productId, Integer quantity){
        User user = userRepository.findById(userId).get();
        Product product = productRepository.findById(productId).get();
        if(product.getStockQuantity() < quantity){
            return "Sorry, only" + product.getStockQuantity() + " items left in stock.";
        }
        CartItem existingItem = cartRepository.findByUserIdAndProductId(userId, productId);

        if(existingItem != null){
            existingItem.setQuantity(existingItem.getQuantity()+quantity);
            cartRepository.save(existingItem);
        } else {
            CartItem newItem = new CartItem();
            newItem.setUser(user);
            newItem.setProduct(product);
            newItem.setQuantity(quantity);
            cartRepository.save(newItem);
        }
        return "Added to cart!";
    }

    public CartResponse getUserCart(Long userId){
        List<CartItem> items = cartRepository.findByUserId(userId);
        List<CartItemDTO> itemDTOs = items.stream().map(item -> new CartItemDTO(
            item.getProduct().getId(),
            item.getProduct().getName(),
            item.getQuantity(),
            item.getProduct().getPrice(),
            item.getQuantity() * item.getProduct().getPrice()
    )).collect(Collectors.toList());

    Double total = itemDTOs.stream().mapToDouble(CartItemDTO::getSubTotal).sum();

    return new CartResponse(itemDTOs, total);
    }

    public String removeFromCart(Long userId, Long productId){
        CartItem item = cartRepository.findByUserIdAndProductId(userId, productId);

        if(item != null){
            cartRepository.delete(item);
            return "Item removed from cart";
        } else {
            throw new RuntimeException("Item not found in cart");
        }
    }
    public String decreaseQuantity(Long userId, Long productId){
        CartItem item = cartRepository.findByUserIdAndProductId(userId, productId);
        if(item == null){
            throw new RuntimeException("Item not found in cart");
        }
        if(item.getQuantity() > 1){
            item.setQuantity(item.getQuantity()-1);
            cartRepository.save(item);
            return "Quantity decreased. New quantity: " + item.getQuantity();
        } else {
            cartRepository.delete(item);
            return "Item removed from cart";
        }
    }
    public String updateQuantity(Long userId, Long productId, Integer newQuantity){
        CartItem item = cartRepository.findByUserIdAndProductId(userId, productId);

        if(item == null){
            throw new RuntimeException("Item not found in cart");
        }
        if(newQuantity <= 0){
            cartRepository.delete(item);
            return "Item removed from cart";
        }
        Product product = item.getProduct();
        if(product.getStockQuantity() < newQuantity){
            return "Sorry, only " + product.getStockQuantity() + " items left in stock.";
        }
        item.setQuantity(newQuantity);
        cartRepository.save(item);
        return "Quantity update to " + newQuantity;
    }
}
