package com.taskmanagement.TaskManagement.Controller;

import com.taskmanagement.TaskManagement.Service.UserService;
import com.taskmanagement.TaskManagement.dto.UpdateProfileRequest;
import com.taskmanagement.TaskManagement.dto.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public UserResponse me(){

        return userService
                .getCurrentUser();

    }

    @PutMapping("/me")
    public UserResponse update(

            @RequestBody
            UpdateProfileRequest request

    ){

        return userService
                .updateProfile(request);

    }
    @PostMapping("/profile-image")
    public UserResponse uploadProfileImage(
            @RequestParam("file") MultipartFile file
    ) throws IOException {

        return userService.uploadProfileImage(file);
    }

}