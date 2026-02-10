package com.example.Final_Project_backend.dto;

import com.example.Final_Project_backend.enums.DeliveryStatus;
import lombok.Data;

@Data

public class UpdateDeliveryStatusRequest {
    private DeliveryStatus status;
}
