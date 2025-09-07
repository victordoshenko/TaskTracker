package com.example.tasktracker.entity;

import com.example.tasktracker.enums.TaskStatus;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.ReadOnlyProperty;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

/**
 * Сущность задачи
 */
@Document(collection = "tasks")
public class Task {

    @Id
    private String id;

    @NotBlank(message = "Task name is required")
    @Size(min = 1, max = 100, message = "Task name must be between 1 and 100 characters")
    @Field("name")
    private String name;

    @Size(max = 500, message = "Description must not exceed 500 characters")
    @Field("description")
    private String description;

    @Field("createdAt")
    private Instant createdAt;

    @Field("updatedAt")
    private Instant updatedAt;

    @NotNull(message = "Task status is required")
    @Field("status")
    private TaskStatus status;

    @NotBlank(message = "Author ID is required")
    @Field("authorId")
    private String authorId;

    @Field("assigneeId")
    private String assigneeId;

    @Field("observerIds")
    private Set<String> observerIds = new HashSet<>();

    // Поля, не попадающие в базу данных
    @ReadOnlyProperty
    private User author;

    @ReadOnlyProperty
    private User assignee;

    @ReadOnlyProperty
    private Set<User> observers = new HashSet<>();

    // Конструкторы
    public Task() {}

    public Task(String name, String description, TaskStatus status, String authorId) {
        this.name = name;
        this.description = description;
        this.status = status;
        this.authorId = authorId;
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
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

    public User getAuthor() {
        return author;
    }

    public void setAuthor(User author) {
        this.author = author;
    }

    public User getAssignee() {
        return assignee;
    }

    public void setAssignee(User assignee) {
        this.assignee = assignee;
    }

    public Set<User> getObservers() {
        return observers;
    }

    public void setObservers(Set<User> observers) {
        this.observers = observers;
    }

    @Override
    public String toString() {
        return "Task{" +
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
