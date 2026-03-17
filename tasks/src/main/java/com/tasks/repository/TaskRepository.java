package com.tasks.repository;

import com.tasks.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task,Integer> {

    List<Task> findByProjectId(Integer projectId);

    List<Task> findByUserId(Integer userId);

    List<Task> findByProjectIdAndUserId(Integer projectId, Integer userId);

    // ✅ Tasks with due date after now (upcoming tasks)
    List<Task> findByUserIdAndDueDateAfter(Integer userId, LocalDateTime now);

    // ✅ Overdue tasks
    List<Task> findByUserIdAndDueDateBefore(Integer userId, LocalDateTime now);

}