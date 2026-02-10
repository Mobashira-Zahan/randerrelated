package com.example.Final_Project_backend.service;

import com.example.Final_Project_backend.entity.Role;
import com.example.Final_Project_backend.entity.User;
import com.example.Final_Project_backend.enums.RoleName;
import com.example.Final_Project_backend.exception.ResourceNotFoundException;
import com.example.Final_Project_backend.repository.RoleRepository;
import com.example.Final_Project_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

  private final UserRepository userRepository;
  private final RoleRepository roleRepository; // added
  private final PasswordEncoder passwordEncoder;

  // ✅ CREATE USER (POST)
  public User createUser(User user) {

    // password encode
    if (user.getPassword() != null && !user.getPassword().isEmpty()) {
      user.setPassword(passwordEncoder.encode(user.getPassword()));
    }

    // default role assign if roles empty
    if (user.getRoles() == null || user.getRoles().isEmpty()) {
      Role defaultRole = roleRepository.findByName(RoleName.ROLE_USER)
        .orElseThrow(() -> new RuntimeException("Default role not found"));
      user.getRoles().add(defaultRole);
    }

    return userRepository.save(user);
  }

  // ✅ GET ALL USERS
  public List<User> getAllUsers() {
    return userRepository.findAll();
  }

  // ✅ GET USER BY ID
  public User getUserById(Long id) {
    return userRepository.findById(id)
      .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id));
  }

  // ✅ UPDATE USER
  public User updateUser(Long id, User updatedUser) {
    User user = userRepository.findById(id)
      .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id));

    user.setUsername(updatedUser.getUsername());
    user.setEmail(updatedUser.getEmail());
    user.setFullName(updatedUser.getFullName());
    user.setAddress(updatedUser.getAddress());
    user.setPhone(updatedUser.getPhone());

    if (updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty()) {
      user.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
    }

    // optional: update roles if provided
    if (updatedUser.getRoles() != null && !updatedUser.getRoles().isEmpty()) {
      user.setRoles(updatedUser.getRoles());
    }

    return userRepository.save(user);
  }

  // ✅ DELETE USER
  public void deleteUser(Long id) {
    User user = userRepository.findById(id)
      .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id));
    userRepository.delete(user);
  }
}
