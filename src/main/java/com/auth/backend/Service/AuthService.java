package com.auth.backend.Service;

import com.auth.backend.DTO.AuthResponse;
import com.auth.backend.DTO.LoginRequest;
import com.auth.backend.DTO.RegisterRequest;

public interface AuthService {

    String register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

}
