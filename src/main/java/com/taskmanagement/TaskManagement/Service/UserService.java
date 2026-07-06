package com.taskmanagement.TaskManagement.Service;

import com.taskmanagement.TaskManagement.dto.UpdateProfileRequest;
import com.taskmanagement.TaskManagement.dto.UserResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface UserService {

    UserResponse getCurrentUser();

    UserResponse updateProfile(
            UpdateProfileRequest request
    );
    UserResponse uploadProfileImage(MultipartFile file) throws IOException;

}