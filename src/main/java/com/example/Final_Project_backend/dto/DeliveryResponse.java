package com.example.Final_Project_backend.dto;

import com.example.Final_Project_backend.enums.DeliveryStatus;
import lombok.Data;

@Data

public class DeliveryResponse {
    private Long id;
    private String address;
    private String phone;
    private DeliveryStatus status;
    private Long orderId;
}
