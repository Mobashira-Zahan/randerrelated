package com.example.Final_Project_backend.dto;

import lombok.Data;

@Data
public class MenuResponse {
    private Long id;
    private String name;
    private String description;
    private double price;
    private boolean available;
    private String imageUrl;
    private Long categoryId;
    private String categoryName;
}
