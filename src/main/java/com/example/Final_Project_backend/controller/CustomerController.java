package com.example.Final_Project_backend.controller;

import com.example.Final_Project_backend.entity.Customer;
import com.example.Final_Project_backend.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    // 🔹 Get customer by userId
    @GetMapping("/user/{userId}")
    public Customer getCustomerByUserId(@PathVariable Long userId) {
        return customerService.getCustomerByUserId(userId);
    }

    // 🔹 Create or update customer
    @PostMapping("/user/{userId}")
    public Customer saveCustomer(
            @PathVariable Long userId,
            @RequestBody Customer customer
    ) {
        return customerService.saveCustomer(userId, customer);
    }


    // 🔹 Update customer by customerId
    @PutMapping("/{customerId}")
    public ResponseEntity<Customer> updateCustomer(
            @PathVariable Long customerId,
            @RequestBody Customer customer
    ) {
        Customer updatedCustomer = customerService.updateCustomer(customerId, customer);
        return ResponseEntity.ok(updatedCustomer);
    }

    // 🔹 Delete customer by customerId
    @DeleteMapping("/{customerId}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long customerId) {
        customerService.deleteCustomer(customerId);
        return ResponseEntity.noContent().build();
    }
}
