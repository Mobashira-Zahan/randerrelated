package com.example.Final_Project_backend.entity;

import com.example.Final_Project_backend.enums.TableStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tables")
public class TableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int tableNumber;
    private int capacity;

    @Enumerated(EnumType.STRING)
    private TableStatus status;

    // ✅ FIX: Service compatibility methods (logic unchanged)

    public int getNumber() {
        return this.tableNumber;
    }

    public void setNumber(int number) {
        this.tableNumber = number;
    }

    public int getSeats() {
        return this.capacity;
    }

    public void setSeats(int seats) {
        this.capacity = seats;
    }
}
