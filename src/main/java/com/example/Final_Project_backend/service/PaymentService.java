package com.example.Final_Project_backend.service;


import com.example.Final_Project_backend.dto.PaymentRequest;
import com.example.Final_Project_backend.dto.PaymentResponse;
import com.example.Final_Project_backend.entity.Order;
import com.example.Final_Project_backend.entity.Payment;
import com.example.Final_Project_backend.enums.PaymentStatus;
import com.example.Final_Project_backend.exception.ResourceNotFoundException;
import com.example.Final_Project_backend.repository.OrderRepository;
import com.example.Final_Project_backend.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    public List<PaymentResponse> getAllPayments() {
        return paymentRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public PaymentResponse getPaymentById(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id " + id));
        return toResponse(payment);
    }

    public PaymentResponse createPayment(PaymentRequest request) {
        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id " + request.getOrderId()));

        Payment payment = new Payment();
        payment.setOrder(order);
        payment.setMethod(request.getMethod());
        payment.setStatus(PaymentStatus.PENDING);
        payment.setAmount(order.getItems().stream()
                .mapToDouble(item -> item.getQuantity() * item.getMenu().getPrice())
                .sum());

        paymentRepository.save(payment);
        return toResponse(payment);
    }

    public PaymentResponse updatePaymentStatus(Long id, PaymentStatus status) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id " + id));
        payment.setStatus(status);
        paymentRepository.save(payment);
        return toResponse(payment);
    }

    public void deletePayment(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id " + id));
        paymentRepository.delete(payment);
    }

    private PaymentResponse toResponse(Payment payment) {
        PaymentResponse response = new PaymentResponse();
        response.setId(payment.getId());
        response.setOrderId(payment.getOrder().getId());
        response.setMethod(payment.getMethod());
        response.setStatus(payment.getStatus());
        response.setAmount(payment.getAmount());
        return response;
    }

    public @Nullable PaymentResponse getPaymentByOrderId(Long id) {

        Payment payment = paymentRepository.findByOrder_Id(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id " + id));
        return toResponse(payment);
    }
}
