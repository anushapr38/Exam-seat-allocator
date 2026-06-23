package com.inventeron.examseat.service;

import com.inventeron.examseat.dto.LoginRequest;
import com.inventeron.examseat.dto.LoginResponse;

public interface AuthService {
    LoginResponse login(LoginRequest request);
}
