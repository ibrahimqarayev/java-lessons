package com.task.taskmanagement.dto.response;

import com.task.taskmanagement.entity.TaskPriority;
import com.task.taskmanagement.entity.TaskStatus;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
public class TaskResponseDto {
    Integer id;
    String title;
    String description;
    TaskStatus taskStatus;
    TaskPriority taskPriority;
    Short taskWeight;
    LocalDateTime createdAt;
    UserResponseDto createdBy;
    UserResponseDto assignee;
}