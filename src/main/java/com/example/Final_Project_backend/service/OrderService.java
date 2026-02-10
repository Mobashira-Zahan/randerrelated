package com.example.Final_Project_backend.service;

import com.example.Final_Project_backend.Mapper.OrderMapper;
import com.example.Final_Project_backend.dto.OrderRequest;
import com.example.Final_Project_backend.dto.OrderResponse;
import com.example.Final_Project_backend.entity.Menu;
import com.example.Final_Project_backend.entity.Order;
import com.example.Final_Project_backend.entity.OrderItem;
import com.example.Final_Project_backend.entity.User;
import com.example.Final_Project_backend.enums.OrderStatus;
import com.example.Final_Project_backend.exception.ResourceNotFoundException;
import com.example.Final_Project_backend.repository.CustomerRepository;
import com.example.Final_Project_backend.repository.MenuRepository;
import com.example.Final_Project_backend.repository.OrderRepository;
import com.example.Final_Project_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final MenuRepository menuRepository;
    private final UserRepository userRepository;   // ✅ ADD
    private final OrderMapper orderMapper;
    private final CustomerRepository customerRepository;

    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(orderMapper::toResponse)
                .collect(Collectors.toList());
    }

    public OrderResponse getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found with id " + id)
                );
        return orderMapper.toResponse(order);
    }

    public OrderResponse createOrder(OrderRequest request) {

        // 1️⃣ Menu list
        List<Menu> menus = menuRepository.findAllById(
                request.getItems()
                        .stream()
                        .map(i -> i.getMenuId())
                        .collect(Collectors.toList())
        );

        // 2️⃣ Order items
        List<OrderItem> orderItems =
                orderMapper.toOrderItems(request.getItems(), menus);

        // 3️⃣ User load (IMPORTANT FIX)
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found")
                );


        // 4️⃣ Order create
        Order order = new Order();
        order.setUser(user);                    // ✅ FIX
        order.setStatus(OrderStatus.PENDING);
        order.setItems(orderItems);
        if (request.getCustomerName()!=null){
            order.setCustomerName(request.getCustomerName());
            order.setPhone(request.getPhone());
            order.setAddress(request.getAddress());
        }
        // 5️⃣ Relation set
        orderItems.forEach(item -> item.setOrder(order));

        // 6️⃣ Save
        Order  orderNew = orderRepository.save(order);

        return orderMapper.toResponse(orderNew);
    }

    public OrderResponse updateOrderStatus(Long id, OrderStatus status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found with id " + id)
                );
        order.setStatus(status);
        orderRepository.save(order);
        return orderMapper.toResponse(order);
    }

    public void deleteOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found with id " + id)
                );
        orderRepository.delete(order);
    }
}
