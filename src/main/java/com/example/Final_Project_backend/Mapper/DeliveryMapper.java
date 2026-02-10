package com.example.Final_Project_backend.mapper;

import com.example.Final_Project_backend.dto.DeliveryResponse;
import com.example.Final_Project_backend.dto.UpdateDeliveryStatusRequest;
import com.example.Final_Project_backend.entity.Delivery;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DeliveryMapper {

    private final ModelMapper modelMapper;

    // Delivery (Entity) → DeliveryResponse
    public DeliveryResponse toResponse(Delivery delivery) {
        return modelMapper.map(delivery, DeliveryResponse.class);
    }

    // UpdateDeliveryStatusRequest → Delivery (partial update use-case)
    public void updateStatus(UpdateDeliveryStatusRequest request, Delivery delivery) {
        delivery.setStatus(request.getStatus());
    }
}

