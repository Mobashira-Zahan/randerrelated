package com.example.Final_Project_backend.dto;

import lombok.Data;



    @Data
    public class OrderItemResponse {
        private Long id;
        private String menuName;
        private int quantity;
        private double price;
    }

