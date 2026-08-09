package com.skillbridge.backend.service;

import com.skillbridge.backend.dto.AuthResponse;
import com.skillbridge.backend.dto.LoginRequest;
import com.skillbridge.backend.dto.RegisterRequest;
import com.skillbridge.backend.dto.UpdateProfileRequest;
import com.skillbridge.backend.dto.UserProfileResponse;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    UserProfileResponse getProfile(String email);

    UserProfileResponse updateProfile(
            String email,
            UpdateProfileRequest request
    );
}
