package com.example.Final_Project_backend.service;

import com.example.Final_Project_backend.entity.TableEntity;
import com.example.Final_Project_backend.enums.TableStatus;
import com.example.Final_Project_backend.exception.ResourceNotFoundException;
import com.example.Final_Project_backend.repository.TableRepository;
import jakarta.persistence.Table;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class TableService {
    private final TableRepository tableRepository;

    public List<TableEntity> getAllTables() {
        return tableRepository.findAll();
    }

    public TableEntity getTableById(Long id) {
        return tableRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Table not found with id " + id));
    }

    public TableEntity createTable(TableEntity table) {
        if (table.getStatus() == null) {
            table.setStatus(TableStatus.AVAILABLE);
        }
        return tableRepository.save(table);
    }

    public TableEntity updateTable(Long id, TableEntity updatedTable) {
        TableEntity table = tableRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Table not found with id " + id));
        table.setNumber(updatedTable.getNumber());
        table.setSeats(updatedTable.getSeats());
        table.setStatus(updatedTable.getStatus());
        return tableRepository.save(table);
    }

    public void deleteTable(Long id) {
        TableEntity table = tableRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Table not found with id " + id));
        tableRepository.delete(table);
    }

    public TableEntity updateStatus(Long id, TableStatus status) {
        TableEntity table = tableRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Table not found with id " + id)
                );

        table.setStatus(status);
        return tableRepository.save(table);
    }

}
