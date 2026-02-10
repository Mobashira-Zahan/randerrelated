package com.example.Final_Project_backend.dto;

import com.example.Final_Project_backend.enums.PaymentMethod;
import com.example.Final_Project_backend.enums.PaymentStatus;
import lombok.Data;

@Data

public class PaymentResponse {
    private Long id;
    private Long orderId;
    private PaymentMethod method;
    private PaymentStatus status;
    private double amount;
}
