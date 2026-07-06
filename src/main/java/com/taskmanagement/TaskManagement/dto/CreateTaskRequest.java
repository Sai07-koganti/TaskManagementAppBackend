package com.taskmanagement.TaskManagement.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateTaskRequest {

    private String title;

    private String description;

    private String status;

    private String priority;

    private LocalDate dueDate;
}