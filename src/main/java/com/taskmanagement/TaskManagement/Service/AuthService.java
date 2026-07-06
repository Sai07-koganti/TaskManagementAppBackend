package com.taskmanagement.TaskManagement.Service;

import com.taskmanagement.TaskManagement.dto.LoginRequest;
import com.taskmanagement.TaskManagement.dto.LoginResponse;
import com.taskmanagement.TaskManagement.dto.RegisterRequest;

public interface AuthService {
    String register(RegisterRequest request);
    LoginResponse login(LoginRequest request);
}
