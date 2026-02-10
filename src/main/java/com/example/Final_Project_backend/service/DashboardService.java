package com.example.Final_Project_backend.service;

import com.example.Final_Project_backend.repository.OrderRepository;
import com.example.Final_Project_backend.repository.PaymentRepository;
import com.example.Final_Project_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor

public class DashboardService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final PaymentRepository paymentRepository;

    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalUsers", userRepository.count());
        stats.put("totalOrders", orderRepository.count());
        stats.put("totalPayments", paymentRepository.count());
        stats.put("totalRevenue", paymentRepository.getTotalRevenue());
        return stats;
    }
}
