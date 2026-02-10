package com.example.Final_Project_backend.dto;

import com.example.Final_Project_backend.enums.PaymentMethod;
import lombok.Data;

@Data

public class PaymentRequest {
    private Long orderId;
    private PaymentMethod method;
}
