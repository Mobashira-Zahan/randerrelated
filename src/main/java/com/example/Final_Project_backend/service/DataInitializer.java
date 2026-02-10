package com.example.Final_Project_backend.service;


import com.example.Final_Project_backend.entity.Role;
import com.example.Final_Project_backend.entity.User;
import com.example.Final_Project_backend.enums.RoleName;
import com.example.Final_Project_backend.repository.RoleRepository;
import com.example.Final_Project_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner initData() {
        return args -> {

            // 1️⃣ Create roles if not exist
            for (RoleName roleName : RoleName.values()) {
                roleRepository.findByName(roleName)
                        .orElseGet(() -> roleRepository.save(
                                new Role(null, roleName)
                        ));
            }

            // 2️⃣ Create SUPER ADMIN if not exist
            userRepository.findByUsername("admin")
                    .orElseGet(() -> {

                        Role superAdminRole = roleRepository
                                .findByName(RoleName.ROLE_ADMIN)
                                .orElseThrow();

                        User superAdmin = new User();
                        superAdmin.setUsername("admin");
                        superAdmin.setEmail("superadmin@restaurant.com");
                        superAdmin.setPassword(
                                passwordEncoder.encode("admin123")
                        );
                        superAdmin.setEnabled(true);
                        superAdmin.setRoles(Set.of(superAdminRole));

                        return userRepository.save(superAdmin);
                    });
        };
    }
}
