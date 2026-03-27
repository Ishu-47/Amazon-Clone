package com.ishu.Amazon.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ishu.Amazon.model.Order;

@Repository
public interface OrderItemRepository extends JpaRepository<Order,Long> {
     
}
