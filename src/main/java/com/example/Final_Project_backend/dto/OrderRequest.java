package com.example.Final_Project_backend.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {
    private String customerName;
    private String phone;
    private String address;
    private Long userId;
    private List<OrderItemRequest> items;
}
