package com.taskmanagement.TaskManagement.Service.impl;

import com.taskmanagement.TaskManagement.Model.User;
import com.taskmanagement.TaskManagement.Repository.UserRepository;
import com.taskmanagement.TaskManagement.Security.JwtService;
import com.taskmanagement.TaskManagement.Service.AuthService;
import com.taskmanagement.TaskManagement.dto.LoginRequest;
import com.taskmanagement.TaskManagement.dto.LoginResponse;
import com.taskmanagement.TaskManagement.dto.RegisterRequest;
import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    public String register(RegisterRequest request) {
        // Check if email already exists
        if (userRepository.findByEmail(request.getEmail()).isPresent())
        {
            throw new RuntimeException("Email already exists");
        }
        User user =
                User.builder()
                        .name(request.getName())
                        .email(request.getEmail())
                        .password( passwordEncoder.encode(request.getPassword()))
                        .build();
        userRepository.save(user);

        return "User Registered Successfully";
    }
    @Override
    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow(
                                () -> new RuntimeException("User Not Found"));

        boolean matches = passwordEncoder.matches(request.getPassword(), user.getPassword());
        //System.out.println("matches"+matches);

        if(!matches){
            throw new RuntimeException("Invalid Credentials");
        }
        String token = jwtService.generateToken(user.getEmail());
        return new LoginResponse(token);
    }
}