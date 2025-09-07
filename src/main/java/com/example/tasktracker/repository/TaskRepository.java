package com.example.tasktracker.repository;

import com.example.tasktracker.entity.Task;
import com.example.tasktracker.enums.TaskStatus;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

/**
 * Репозиторий для работы с задачами
 */
@Repository
public interface TaskRepository extends ReactiveMongoRepository<Task, String> {

    /**
     * Найти все задачи по автору
     */
    Flux<Task> findByAuthorId(String authorId);

    /**
     * Найти все задачи по исполнителю
     */
    Flux<Task> findByAssigneeId(String assigneeId);

    /**
     * Найти все задачи по статусу
     */
    Flux<Task> findByStatus(TaskStatus status);

    /**
     * Найти все задачи, где пользователь является наблюдателем
     */
    Flux<Task> findByObserverIdsContaining(String observerId);

    /**
     * Найти все задачи по автору и статусу
     */
    Flux<Task> findByAuthorIdAndStatus(String authorId, TaskStatus status);
}
