package com.example.Final_Project_backend.service;

import com.example.Final_Project_backend.dto.MenuRequest;
import com.example.Final_Project_backend.dto.MenuResponse;
import com.example.Final_Project_backend.entity.Category;
import com.example.Final_Project_backend.entity.Menu;
import com.example.Final_Project_backend.exception.ResourceNotFoundException;
import com.example.Final_Project_backend.Mapper.MenuMapper;
import com.example.Final_Project_backend.repository.CategoryRepository;
import com.example.Final_Project_backend.repository.MenuRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuService {

    private final MenuRepository menuRepository;
    private final CategoryRepository categoryRepository;
    private final MenuMapper menuMapper;

    /* CREATE */
    public MenuResponse create(MenuRequest request) {
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Category not found with id " + request.getCategoryId()
                ));

        Menu menu = new Menu();
        menu.setName(request.getName());
        menu.setDescription(request.getDescription());
        menu.setPrice(request.getPrice());
        menu.setAvailable(request.isAvailable());
        menu.setImageUrl(request.getImageUrl());
        menu.setCategory(category);

        menuRepository.save(menu);
        return menuMapper.toResponse(menu);
    }

    /* READ ALL */
    public List<MenuResponse> getAll() {
        return menuRepository.findAll()
                .stream()
                .map(menuMapper::toResponse)
                .toList();
    }

    /* READ BY ID */
    public MenuResponse getById(Long id) {
        Menu menu = menuRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Menu not found with id " + id
                ));
        return menuMapper.toResponse(menu);
    }

    /* UPDATE */
    public MenuResponse update(Long id, MenuRequest request) {
        Menu menu = menuRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Menu not found with id " + id
                ));

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Category not found with id " + request.getCategoryId()
                ));

        menu.setName(request.getName());
        menu.setDescription(request.getDescription());
        menu.setPrice(request.getPrice());
        menu.setAvailable(request.isAvailable());
        menu.setImageUrl(request.getImageUrl());
        menu.setCategory(category);

        menuRepository.save(menu);
        return menuMapper.toResponse(menu);
    }

    /* DELETE */
    public void delete(Long id) {
        Menu menu = menuRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Menu not found with id " + id
                ));
        menuRepository.delete(menu);
    }
}

