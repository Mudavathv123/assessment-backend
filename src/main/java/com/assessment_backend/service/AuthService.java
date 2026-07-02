package com.assessment_backend.service;

import com.assessment_backend.dto.LoginRequest;
import com.assessment_backend.dto.LoginResponse;
import com.assessment_backend.dto.RegisterRequest;

public interface AuthService {

    void register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

}
