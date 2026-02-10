package com.example.Final_Project_backend.controller;

import com.example.Final_Project_backend.dto.MenuRequest;
import com.example.Final_Project_backend.dto.MenuResponse;
import com.example.Final_Project_backend.service.MenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
@RequiredArgsConstructor
public class MenuController {

    private final MenuService menuService;

    /* CREATE */
    @PostMapping
    public ResponseEntity<MenuResponse> create(@RequestBody MenuRequest request) {
        return ResponseEntity.ok(menuService.create(request));
    }

    /* READ ALL */
    @GetMapping
    public ResponseEntity<List<MenuResponse>> getAll() {
        return ResponseEntity.ok(menuService.getAll());
    }

    /* READ BY ID */
    @GetMapping("/{id}")
    public ResponseEntity<MenuResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(menuService.getById(id));
    }

    /* UPDATE */
    @PutMapping("/{id}")
    public ResponseEntity<MenuResponse> update(
            @PathVariable Long id,
            @RequestBody MenuRequest request
    ) {
        return ResponseEntity.ok(menuService.update(id, request));
    }

    /* DELETE */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        menuService.delete(id);
        return ResponseEntity.ok("Menu deleted successfully");
    }
}
