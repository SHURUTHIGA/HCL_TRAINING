package com.hcl.books_api.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.hcl.books_api.dto.AuthResponse;
import com.hcl.books_api.dto.RegisterRequest;
import com.hcl.books_api.entity.Role;
import com.hcl.books_api.entity.User;
import com.hcl.books_api.repository.UserRepository;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username is already taken");
        }

        // Public registration always creates USER. A client cannot register as ADMIN.
        User user = new User(
            request.getUsername(),
            passwordEncoder.encode(request.getPassword()),
            Role.USER
        );
        userRepository.save(user);

        return new AuthResponse(user.getUsername(), user.getRole().name(), "Registration successful");
    }
}
