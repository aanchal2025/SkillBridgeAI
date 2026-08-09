package com.skillbridge.backend.controller;

import com.skillbridge.backend.dto.UserProfileResponse;
import com.skillbridge.backend.service.AuthService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.skillbridge.backend.dto.UpdateProfileRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final AuthService authService;

    public UserController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/profile")
    public UserProfileResponse getProfile(Authentication authentication) {

        String email = authentication.getName();

        return authService.getProfile(email);
    }

@PutMapping("/profile")
    public UserProfileResponse updateProfile(
        Authentication authentication,
        @Valid @RequestBody UpdateProfileRequest request) {

        String email = authentication.getName();

        return authService.updateProfile(email, request);
}
}