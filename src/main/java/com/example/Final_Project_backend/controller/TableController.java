package com.example.Final_Project_backend.controller;

import com.example.Final_Project_backend.entity.TableEntity;
import com.example.Final_Project_backend.enums.TableStatus;
import com.example.Final_Project_backend.service.TableService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/table")
@RequiredArgsConstructor

public class TableController {
    private final TableService tableService;

    @GetMapping
    public ResponseEntity<List<TableEntity>> getAllTables() {
        return ResponseEntity.ok(tableService.getAllTables());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TableEntity> getTableById(@PathVariable Long id) {
        return ResponseEntity.ok(tableService.getTableById(id));
    }

    @PostMapping
    public ResponseEntity<TableEntity> createTable(@RequestBody TableEntity table) {
        return ResponseEntity.ok(tableService.createTable(table));
    }



    @PutMapping("/{id}")
    public ResponseEntity<TableEntity> updateTable(@PathVariable Long id, @RequestBody TableEntity table) {
        return ResponseEntity.ok(tableService.updateTable(id, table));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<TableEntity> updateStatus(
            @PathVariable Long id,
            @RequestParam TableStatus status
    ) {
        return ResponseEntity.ok(tableService.updateStatus(id, status));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTable(@PathVariable Long id) {
        tableService.deleteTable(id);
        return ResponseEntity.ok("Table deleted successfully");
    }
}
