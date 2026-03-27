package com.ishu.Amazon.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ishu.Amazon.model.Order;
import com.ishu.Amazon.service.OrderService;
import java.util.*;

// @CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping("/checkout/{userId}")
    public String placeOrder(@PathVariable Long userId){
        try{
            return orderService.checkout(userId);
        } catch (RuntimeException e){
            return "Order Failed: " + e.getMessage();
        }
    }
    @GetMapping("/history/{userId}")
    public List<Order> getHistory(@PathVariable Long userId){
        return orderService.getOrderHistory(userId);
    }
}
