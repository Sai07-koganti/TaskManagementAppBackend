package com.taskmanagement.TaskManagement.Repository;

import com.taskmanagement.TaskManagement.Model.Task;
import com.taskmanagement.TaskManagement.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task,Long> {
    List<Task> findByUser(User user);
}
