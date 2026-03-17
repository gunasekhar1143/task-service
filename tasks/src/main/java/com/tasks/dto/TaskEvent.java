package com.tasks.dto;

import lombok.*;

@Setter
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Data
public class TaskEvent {
    private String eventType;
    private Integer taskId;
    private String taskTitle;
    private Integer userId;
}
