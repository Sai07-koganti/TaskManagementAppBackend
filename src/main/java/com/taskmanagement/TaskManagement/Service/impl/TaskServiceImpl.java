package com.taskmanagement.TaskManagement.Service.impl;

import com.taskmanagement.TaskManagement.Model.Task;
import com.taskmanagement.TaskManagement.Model.User;
import com.taskmanagement.TaskManagement.Repository.TaskRepository;
import com.taskmanagement.TaskManagement.Repository.UserRepository;
import com.taskmanagement.TaskManagement.Service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private User getCurrentUser() {
        String email = SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();
        System.out.println("Current Email = " + email);
        return userRepository
                .findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User Not Found"));
    }

    @Override
    public Task createTask(Task task)
    {
        User user = getCurrentUser();
        task.setUser(user);
        return taskRepository.save(task);
    }
    @Override
    public List<Task> getAllTasks() {
        User user = getCurrentUser();
        return taskRepository.findByUser(user);
    }
    @Override
    public void deleteTask(Long id) {
        Task task = taskRepository
                        .findById(id)
                        .orElseThrow(() -> new RuntimeException("Task Not Found"));
        taskRepository.delete(task);
    }
    @Override
    public Task updateTask(Long id, Task task)
    {
        Task existingTask = taskRepository.findById(id).orElseThrow(
                                () -> new RuntimeException("Task Not Found"));

        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setStatus(task.getStatus());
        existingTask.setPriority(task.getPriority());
        existingTask.setDueDate(task.getDueDate());

        return taskRepository.save(existingTask);
    }

}