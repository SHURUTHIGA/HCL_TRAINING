
package com.hcl.books_api.controller;

import jakarta.validation.Valid;
import com.hcl.books_api.dto.LoginRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.hcl.books_api.dto.AuthResponse;
import com.hcl.books_api.dto.RegisterRequest;
import com.hcl.books_api.dto.RegisterResponse;
import com.hcl.books_api.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }
   @PostMapping("/login")
public AuthResponse login(@Valid @RequestBody LoginRequest request) {
    return authService.login(request);
}
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public RegisterResponse register(
            @Valid @RequestBody RegisterRequest request) {

        return authService.register(request);
    }
}
