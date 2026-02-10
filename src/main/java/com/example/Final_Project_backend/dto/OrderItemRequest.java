package com.example.Final_Project_backend.dto;

import lombok.Data;

@Data

public class OrderItemRequest {
    private Long menuId;
    private int quantity;
}
