package com.example.Final_Project_backend.entity;

import com.example.Final_Project_backend.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> items;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private String customerName;
    private String phone;
    private String address;

    private Double totalAmount;
    private LocalDateTime createdAt;

    @OneToOne(mappedBy = "order", cascade = CascadeType.ALL)
    private Payment payment;

    @OneToOne(mappedBy = "order", cascade = CascadeType.ALL)
    private Delivery delivery;

    @ManyToOne
    @JoinColumn(name = "table_id")
    private TableEntity table;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @PrePersist
    public void setCreatedAt() {
        this.createdAt = LocalDateTime.now();
    }


    // 👇 Methods to fix DeliveryService red
    public String getAddress() {
        return this.user != null ? this.user.getAddress() : null;
    }

    public String getPhone() {
        return this.user != null ? this.user.getPhone() : null;
    }


    public String getCustomerName() {
        return this.customer != null ? this.customer.getName() : null;
    }
}
