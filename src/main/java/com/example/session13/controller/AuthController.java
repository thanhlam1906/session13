package com.example.session13.controller;

import com.example.session13.model.dto.request.LoginRequest;
import com.example.session13.model.dto.request.RegisterRequest;
import com.example.session13.model.dto.response.ApiDataResponse;
import com.example.session13.model.entity.User;
import com.example.session13.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiDataResponse<User>> register(@RequestBody RegisterRequest request) {
        User user = authService.register(request);
        ApiDataResponse<User> response = ApiDataResponse.<User>builder()
                .success(true)
                .message("User registered successfully")
                .data(user)
                .httpStatus(HttpStatus.CREATED)
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiDataResponse<User>> login(@RequestBody LoginRequest request) {
        try {
            User user = authService.login(request);
            ApiDataResponse<User> response = ApiDataResponse.<User>builder()
                    .success(true)
                    .message("Login successfully")
                    .data(user)
                    .httpStatus(HttpStatus.OK)
                    .build();
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            ApiDataResponse<User> response = ApiDataResponse.<User>builder()
                    .success(false)
                    .message("username or password incorrect")
                    .data(null)
                    .httpStatus(HttpStatus.UNAUTHORIZED)
                    .build();
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }
}


