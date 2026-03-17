package com.tasks.service;

import com.tasks.dto.TaskEvent;
import com.tasks.entity.Task;
import com.tasks.repository.TaskRepository;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    private TaskRepository taskRepository;
    private TaskProducer taskProducer;

    public TaskServiceImpl(TaskRepository taskRepository,TaskProducer taskProducer){
        this.taskRepository = taskRepository;
        this.taskProducer=taskProducer;
    }

    @Override
    public Task createTask(Task task) {
        TaskEvent event = new TaskEvent(
                "TASK_ASSIGNED",
                task.getId(),
                task.getTitle(),
                task.getUserId()
        );
        Task savedTask= taskRepository.save(task);
        taskProducer.sendTaskCreated(event);
        return savedTask;
    }

    @Override
    public Task getTaskById(Integer id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Task updateTask(Integer id, Task task) {

        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));

        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setStatus(task.getStatus());
        existingTask.setProjectId(task.getProjectId());
        existingTask.setUserId(task.getUserId());
        existingTask.setDueDate(task.getDueDate());

        return taskRepository.save(existingTask);
    }

    @Override
    public void deleteTask(Integer id) {

        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));

        taskRepository.delete(existingTask);
    }

    @Override
    public List<Task> getTasksByProjectId(Integer projectId) {
        return taskRepository.findByProjectId(projectId);
    }

    @Override
    public List<Task> getTasksByUserId(Integer userId) {
        return taskRepository.findByUserId(userId);
    }

    @Override
    public List<Task> getTasksByProjectIdAndAssignedTo(Integer projectId, Integer userId) {
        return taskRepository.findByProjectIdAndUserId(projectId, userId);
    }
}