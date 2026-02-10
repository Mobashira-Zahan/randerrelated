package com.example.Final_Project_backend.repository;

import com.example.Final_Project_backend.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepository   extends JpaRepository<Category, Long> {

    Optional<Category> findByName(String name);

    // Duplicate category prevent করার জন্য
    boolean existsByName(String name);



}
