package com.ishu.Amazon.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ishu.Amazon.Repository.CartRepository;
import com.ishu.Amazon.Repository.OrderRepository;
import com.ishu.Amazon.Repository.ProductRepository;
import com.ishu.Amazon.model.CartItem;
import com.ishu.Amazon.model.Order;
import com.ishu.Amazon.model.OrderItem;
import com.ishu.Amazon.model.Product;

import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private ProductRepository productRepository;

    @Transactional
    public String checkout(Long userId) {
        List<CartItem> cartItems = cartRepository.findByUserId(userId);
        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty()");
        }
        Order order = new Order();
        order.setUser(cartItems.get(0).getUser());
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("CONFIRMED");

        double total = 0;
        List<OrderItem> orderItems = new ArrayList<>();
        for (CartItem cartItem : cartItems) {
            Product product = cartItem.getProduct();

            if (product.getStockQuantity() < cartItem.getQuantity()) {
                throw new RuntimeException("Not enough stock for " + product.getName());
            }
            product.setStockQuantity(product.getStockQuantity() - cartItem.getQuantity());
            productRepository.save(product);

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPriceAtPurchase(product.getPrice());

            total += product.getPrice() * cartItem.getQuantity();
            orderItems.add(orderItem);
        }
        order.setTotalAmount(total);
        order.setOrderItems(orderItems);
        orderRepository.save(order);

        cartRepository.deleteAll(cartItems);
        return "Order placed successfully! Order ID: " + order.getId();
    }
    public List<Order> getOrderHistory(Long userId){
        return orderRepository.findByUserId(userId);
    }

}
