package com.hcl.books_api.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.hcl.books_api.entity.Role;
import com.hcl.books_api.entity.User;
import com.hcl.books_api.repository.UserRepository;

@Configuration
public class AdminSeeder {

    @Bean
    CommandLineRunner seedAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            @Value("${app.admin.username:}") String adminUsername,
            @Value("${app.admin.password:}") String adminPassword) {

        return args -> {
            // No hard-coded admin credentials. Set both environment properties to create an admin.
            if (adminUsername == null || adminUsername.isBlank()
                    || adminPassword == null || adminPassword.isBlank()) {
                return;
            }
            if (!userRepository.existsByUsername(adminUsername)) {
                userRepository.save(new User(
                    adminUsername,
                    passwordEncoder.encode(adminPassword),
                    Role.ADMIN
                ));
                System.out.println("Initial ADMIN account created: " + adminUsername);
            }
        };
    }
}
