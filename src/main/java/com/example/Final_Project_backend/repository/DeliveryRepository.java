package com.example.Final_Project_backend.repository;

import com.example.Final_Project_backend.entity.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeliveryRepository  extends JpaRepository<Delivery, Long> {
}
