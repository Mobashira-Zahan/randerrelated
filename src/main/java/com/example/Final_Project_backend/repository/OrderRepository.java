package com.example.Final_Project_backend.repository;

import com.example.Final_Project_backend.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository  extends JpaRepository<Order, Long> {
}
