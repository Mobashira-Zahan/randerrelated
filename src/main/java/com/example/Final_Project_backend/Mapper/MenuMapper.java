package com.example.Final_Project_backend.Mapper;

import com.example.Final_Project_backend.dto.MenuResponse;
import com.example.Final_Project_backend.entity.Menu;
import org.springframework.stereotype.Component;

@Component
public class MenuMapper {

    public MenuResponse toResponse(Menu menu) {
        MenuResponse res = new MenuResponse();
        res.setId(menu.getId());
        res.setName(menu.getName());
        res.setDescription(menu.getDescription());
        res.setPrice(menu.getPrice());
        res.setAvailable(menu.isAvailable());
        res.setImageUrl(menu.getImageUrl());

        if (menu.getCategory() != null) {
            res.setCategoryId(menu.getCategory().getId());
            res.setCategoryName(menu.getCategory().getName().name());
        }

        return res;
    }
}
