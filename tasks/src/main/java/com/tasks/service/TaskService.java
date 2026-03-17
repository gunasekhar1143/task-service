package com.tasks.service;

import com.tasks.entity.Task;

import java.util.List;

public interface TaskService {

    Task createTask(Task task);

    Task getTaskById(Integer id);

    List<Task> getAllTasks();

    Task updateTask(Integer id, Task task);

    void deleteTask(Integer id);

    List<Task> getTasksByProjectId(Integer projectId);

    List<Task> getTasksByUserId(Integer userId);

    List<Task> getTasksByProjectIdAndAssignedTo(Integer projectId, Integer userId);
}
