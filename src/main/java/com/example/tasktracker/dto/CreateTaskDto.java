package com.example.tasktracker.dto;

import com.example.tasktracker.enums.TaskStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTO для создания задачи
 */
public class CreateTaskDto {

    @NotBlank(message = "Task name is required")
    @Size(min = 1, max = 100, message = "Task name must be between 1 and 100 characters")
    private String name;

    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;

    @NotNull(message = "Task status is required")
    private TaskStatus status;

    @NotBlank(message = "Author ID is required")
    private String authorId;

    private String assigneeId;

    // Конструкторы
    public CreateTaskDto() {}

    public CreateTaskDto(String name, String description, TaskStatus status, String authorId) {
        this.name = name;
        this.description = description;
        this.status = status;
        this.authorId = authorId;
    }

    // Геттеры и сеттеры
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public String getAuthorId() {
        return authorId;
    }

    public void setAuthorId(String authorId) {
        this.authorId = authorId;
    }

    public String getAssigneeId() {
        return assigneeId;
    }

    public void setAssigneeId(String assigneeId) {
        this.assigneeId = assigneeId;
    }

    @Override
    public String toString() {
        return "CreateTaskDto{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", status=" + status +
                ", authorId='" + authorId + '\'' +
                ", assigneeId='" + assigneeId + '\'' +
                '}';
    }
}
