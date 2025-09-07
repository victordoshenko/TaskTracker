package com.example.tasktracker.dto;

import com.example.tasktracker.enums.TaskStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

/**
 * DTO для задачи
 */
public class TaskDto {

    private String id;

    @NotBlank(message = "Task name is required")
    @Size(min = 1, max = 100, message = "Task name must be between 1 and 100 characters")
    private String name;

    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;

    private Instant createdAt;
    private Instant updatedAt;

    @NotNull(message = "Task status is required")
    private TaskStatus status;

    @NotBlank(message = "Author ID is required")
    private String authorId;

    private String assigneeId;
    private Set<String> observerIds = new HashSet<>();

    // Вложенные сущности
    private UserDto author;
    private UserDto assignee;
    private Set<UserDto> observers = new HashSet<>();

    // Конструкторы
    public TaskDto() {}

    public TaskDto(String name, String description, TaskStatus status, String authorId) {
        this.name = name;
        this.description = description;
        this.status = status;
        this.authorId = authorId;
    }

    // Геттеры и сеттеры
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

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

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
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

    public Set<String> getObserverIds() {
        return observerIds;
    }

    public void setObserverIds(Set<String> observerIds) {
        this.observerIds = observerIds;
    }

    public UserDto getAuthor() {
        return author;
    }

    public void setAuthor(UserDto author) {
        this.author = author;
    }

    public UserDto getAssignee() {
        return assignee;
    }

    public void setAssignee(UserDto assignee) {
        this.assignee = assignee;
    }

    public Set<UserDto> getObservers() {
        return observers;
    }

    public void setObservers(Set<UserDto> observers) {
        this.observers = observers;
    }

    @Override
    public String toString() {
        return "TaskDto{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", status=" + status +
                ", authorId='" + authorId + '\'' +
                ", assigneeId='" + assigneeId + '\'' +
                ", observerIds=" + observerIds +
                '}';
    }
}
