package com.example.Final_Project_backend.Mapper;

import com.example.Final_Project_backend.dto.OrderItemRequest;
import com.example.Final_Project_backend.dto.OrderResponse;
import com.example.Final_Project_backend.entity.Menu;
import com.example.Final_Project_backend.entity.Order;
import com.example.Final_Project_backend.entity.OrderItem;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component

public class OrderMapper {

    public OrderResponse toResponse(Order order) {
        OrderResponse response = new OrderResponse();

        response.setId(order.getId());

        // 👇 User থেকে data আসবে (logic same, source fixed)

        if (order.getCustomerName()==null){
            response.setCustomerName(order.getUser().getFullName());
            response.setPhone(order.getUser().getPhone());
            response.setAddress(order.getUser().getAddress());
        }

        response.setStatus(order.getStatus().name());

        List<OrderResponse.OrderItemResponse> items =
                order.getItems().stream().map(item -> {

                    OrderResponse.OrderItemResponse i =
                            new OrderResponse.OrderItemResponse();

                    i.setId(item.getId());
                    i.setMenuName(item.getMenu().getName());
                    i.setQuantity(item.getQuantity());
                    i.setPrice(item.getMenu().getPrice());

                    return i;
                }).collect(Collectors.toList());

        response.setItems(items);
        return response;
    }

    public List<OrderItem> toOrderItems(
            List<OrderItemRequest> itemRequests,
            List<Menu> menus) {

        return itemRequests.stream().map(req -> {

            OrderItem item = new OrderItem();

            Menu menu = menus.stream()
                    .filter(m -> m.getId().equals(req.getMenuId()))
                    .findFirst()
                    .orElseThrow(() ->
                            new RuntimeException("Menu not found with id " + req.getMenuId())
                    );

            item.setMenu(menu);
            item.setQuantity(req.getQuantity());
            item.setPrice(menu.getPrice()); // snapshot price

            return item;

        }).collect(Collectors.toList());
    }


}
