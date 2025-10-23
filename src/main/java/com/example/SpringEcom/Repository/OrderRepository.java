package com.example.SpringEcom.Repository;

import com.example.SpringEcom.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer > {
    Optional<Order> findByOrderId(String orderId);
}
