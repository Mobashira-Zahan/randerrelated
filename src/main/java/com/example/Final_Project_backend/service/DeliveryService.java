package com.example.Final_Project_backend.service;

import com.example.Final_Project_backend.dto.DeliveryResponse;
import com.example.Final_Project_backend.dto.UpdateDeliveryStatusRequest;
import com.example.Final_Project_backend.entity.Delivery;
import com.example.Final_Project_backend.entity.Order;
import com.example.Final_Project_backend.enums.DeliveryStatus;
import com.example.Final_Project_backend.exception.ResourceNotFoundException;
import com.example.Final_Project_backend.repository.DeliveryRepository;
import com.example.Final_Project_backend.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class DeliveryService {
    private final DeliveryRepository deliveryRepository;
    private final OrderRepository orderRepository;

    public List<DeliveryResponse> getAllDeliveries() {
        return deliveryRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public DeliveryResponse getDeliveryById(Long id) {
        Delivery delivery = deliveryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Delivery not found with id " + id));
        return toResponse(delivery);
    }

    public DeliveryResponse createDelivery(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id " + orderId));

        Delivery delivery = new Delivery();
        delivery.setOrder(order);
        delivery.setAddress(order.getAddress());
        delivery.setPhone(order.getPhone());
        delivery.setStatus(DeliveryStatus.PENDING);

        deliveryRepository.save(delivery);
        return toResponse(delivery);
    }

    public DeliveryResponse updateDeliveryStatus(Long id, UpdateDeliveryStatusRequest request) {
        Delivery delivery = deliveryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Delivery not found with id " + id));
        delivery.setStatus(request.getStatus());
        deliveryRepository.save(delivery);
        return toResponse(delivery);
    }

    public void deleteDelivery(Long id) {
        Delivery delivery = deliveryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Delivery not found with id " + id));
        deliveryRepository.delete(delivery);
    }

    private DeliveryResponse toResponse(Delivery delivery) {
        DeliveryResponse response = new DeliveryResponse();
        response.setId(delivery.getId());
        response.setAddress(delivery.getAddress());
        response.setPhone(delivery.getPhone());
        response.setStatus(delivery.getStatus());
        response.setOrderId(delivery.getOrder().getId());
        return response;
    }

}
