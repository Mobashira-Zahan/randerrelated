package com.example.Final_Project_backend.service;

import com.example.Final_Project_backend.entity.Customer;
import com.example.Final_Project_backend.entity.User;
import com.example.Final_Project_backend.exception.ResourceNotFoundException;
import com.example.Final_Project_backend.repository.CustomerRepository;
import com.example.Final_Project_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;

    // 🔹 Get customer by userId
    public Customer getCustomerByUserId(Long userId) {
        return customerRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found for user id " + userId));
    }

    // 🔹 Create or Update customer (POST)
    public Customer saveCustomer(Long userId, Customer request) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id " + userId));

        Customer customer = customerRepository.findByUserId(userId)
                .orElse(new Customer());

        customer.setName(request.getName());
        customer.setPhone(request.getPhone());
        customer.setAddress(request.getAddress());
        customer.setUser(user);

        return customerRepository.save(customer);
    }

    // 🔹 Update customer (PUT)
    public Customer updateCustomer(Long customerId, Customer request) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found with id " + customerId));

        customer.setName(request.getName());
        customer.setPhone(request.getPhone());
        customer.setAddress(request.getAddress());

        return customerRepository.save(customer);
    }

    // 🔹 Delete customer
    public void deleteCustomer(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found with id " + customerId));

        customerRepository.delete(customer);
    }
}
