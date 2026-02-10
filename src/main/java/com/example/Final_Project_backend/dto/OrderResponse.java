


package com.example.Final_Project_backend.dto;

import lombok.Data;
import java.util.List;

@Data
public class OrderResponse {

    private Long id;
    private String customerName;
    private String phone;
    private String address;
    private String status;
    private List<OrderItemResponse> items;

    // ✅ Nested DTO (ঠিক জায়গা)
    @Data
    public static class OrderItemResponse {
        private Long id;
        private String menuName;
        private int quantity;
        private double price;
    }
}

