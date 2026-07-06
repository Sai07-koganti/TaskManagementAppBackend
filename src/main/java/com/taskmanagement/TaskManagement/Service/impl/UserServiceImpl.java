package com.taskmanagement.TaskManagement.Service.impl;

import com.taskmanagement.TaskManagement.Model.User;
import com.taskmanagement.TaskManagement.Repository.UserRepository;
import com.taskmanagement.TaskManagement.Service.UserService;
import com.taskmanagement.TaskManagement.dto.UpdateProfileRequest;
import com.taskmanagement.TaskManagement.dto.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private User getCurrentUserEntity(){

        String email =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        return userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User Not Found"
                        ));
    }
    @Override
    public UserResponse getCurrentUser(){

        User user =
                getCurrentUserEntity();

        return UserResponse.builder()

                .id(user.getId())

                .name(user.getName())

                .email(user.getEmail())

                .profileImage(
                        user.getProfileImage()
                )

                .build();

    }
    @Override
    public UserResponse updateProfile(UpdateProfileRequest request) {

        User user = getCurrentUserEntity();

        user.setName(request.getName());

        userRepository.save(user);

        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .profileImage(user.getProfileImage())
                .build();
    }
    @Override
    public UserResponse uploadProfileImage(MultipartFile file) throws IOException {

        User user = getCurrentUserEntity();

        String fileName =
                UUID.randomUUID() + "-" + file.getOriginalFilename();

        Path uploadPath =
                Paths.get("uploads/profile");

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        Files.copy(
                file.getInputStream(),
                uploadPath.resolve(fileName),
                StandardCopyOption.REPLACE_EXISTING
        );

        user.setProfileImage(fileName);

        userRepository.save(user);

        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .profileImage(fileName)
                .build();
    }
}

