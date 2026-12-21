
package com.hcl.books_api.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import com.hcl.books_api.dto.LoginRequest;
import com.hcl.books_api.security.JwtService;
import com.hcl.books_api.dto.AuthResponse;
import com.hcl.books_api.dto.RegisterRequest;
import com.hcl.books_api.dto.RegisterResponse;
import com.hcl.books_api.entity.Role;
import com.hcl.books_api.entity.User;
import com.hcl.books_api.repository.UserRepository;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    public AuthService(
        UserRepository userRepository,
        PasswordEncoder passwordEncoder,
        AuthenticationManager authenticationManager,
        JwtService jwtService) {

    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
    this.authenticationManager = authenticationManager;
    this.jwtService = jwtService;
}public AuthResponse login(LoginRequest request) {

    authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(
            request.getUsername(),
            request.getPassword()
        )
    );

    String accessToken =
        jwtService.generateAccessToken(request.getUsername());

    return new AuthResponse(
        accessToken,
        "Bearer",
        300
    );
}
    public RegisterResponse register(RegisterRequest request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Username is already taken"
            );
        }

        User user = new User(
            request.getUsername(),
            passwordEncoder.encode(request.getPassword()),
            Role.USER
        );

        userRepository.save(user);

        return new RegisterResponse(
            user.getUsername(),
            user.getRole().name(),
            "Registration successful"
        );
    }
}
