package com.example.tasktracker.service;

import com.example.tasktracker.dto.CreateTaskDto;
import com.example.tasktracker.dto.TaskDto;
import com.example.tasktracker.entity.Task;
import com.example.tasktracker.entity.User;
import com.example.tasktracker.mapper.TaskMapper;
import com.example.tasktracker.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

/**
 * Сервис для работы с задачами
 */
@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;
    private final UserService userService;
    private final com.example.tasktracker.mapper.UserMapper userMapper;

    @Autowired
    public TaskService(TaskRepository taskRepository, TaskMapper taskMapper, UserService userService, com.example.tasktracker.mapper.UserMapper userMapper) {
        this.taskRepository = taskRepository;
        this.taskMapper = taskMapper;
        this.userService = userService;
        this.userMapper = userMapper;
    }

    /**
     * Найти все задачи с вложенными сущностями
     */
    public Flux<TaskDto> findAll() {
        return taskRepository.findAll()
                .flatMap(this::enrichTaskWithUsers)
                .onErrorResume(throwable -> {
                    // Логируем ошибку и возвращаем пустой поток
                    System.err.println("Error enriching task with users: " + throwable.getMessage());
                    return Flux.empty();
                });
    }

    /**
     * Найти задачу по ID с вложенными сущностями
     */
    public Mono<TaskDto> findById(String id) {
        return taskRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Task not found")))
                .flatMap(this::enrichTaskWithUsers);
    }

    /**
     * Создать задачу
     */
    public Mono<TaskDto> create(CreateTaskDto createTaskDto) {
        // Проверяем существование автора
        return userService.findUserById(createTaskDto.getAuthorId())
                .switchIfEmpty(Mono.error(new RuntimeException("Author not found")))
                .flatMap(author -> {
                    // Если указан исполнитель, проверяем его существование
                    if (createTaskDto.getAssigneeId() != null && !createTaskDto.getAssigneeId().isEmpty()) {
                        return userService.findUserById(createTaskDto.getAssigneeId())
                                .switchIfEmpty(Mono.error(new RuntimeException("Assignee not found")))
                                .map(assignee -> {
                                    Task task = taskMapper.toEntity(createTaskDto);
                                    task.setCreatedAt(Instant.now());
                                    task.setUpdatedAt(Instant.now());
                                    return task;
                                });
                    } else {
                        Task task = taskMapper.toEntity(createTaskDto);
                        task.setCreatedAt(Instant.now());
                        task.setUpdatedAt(Instant.now());
                        return Mono.just(task);
                    }
                })
                .flatMap(taskRepository::save)
                .flatMap(this::enrichTaskWithUsers);
    }

    /**
     * Обновить задачу
     */
    public Mono<TaskDto> update(String id, TaskDto taskDto) {
        return taskRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Task not found")))
                .flatMap(existingTask -> {
                    // Проверяем существование автора
                    return userService.findUserById(taskDto.getAuthorId())
                            .switchIfEmpty(Mono.error(new RuntimeException("Author not found")))
                            .flatMap(author -> {
                                // Если указан исполнитель, проверяем его существование
                                if (taskDto.getAssigneeId() != null && !taskDto.getAssigneeId().isEmpty()) {
                                    return userService.findUserById(taskDto.getAssigneeId())
                                            .switchIfEmpty(Mono.error(new RuntimeException("Assignee not found")))
                                            .map(assignee -> {
                                                existingTask.setName(taskDto.getName());
                                                existingTask.setDescription(taskDto.getDescription());
                                                existingTask.setStatus(taskDto.getStatus());
                                                existingTask.setAuthorId(taskDto.getAuthorId());
                                                existingTask.setAssigneeId(taskDto.getAssigneeId());
                                                existingTask.setObserverIds(taskDto.getObserverIds());
                                                existingTask.setUpdatedAt(Instant.now());
                                                return existingTask;
                                            });
                                } else {
                                    existingTask.setName(taskDto.getName());
                                    existingTask.setDescription(taskDto.getDescription());
                                    existingTask.setStatus(taskDto.getStatus());
                                    existingTask.setAuthorId(taskDto.getAuthorId());
                                    existingTask.setAssigneeId(taskDto.getAssigneeId());
                                    existingTask.setObserverIds(taskDto.getObserverIds());
                                    existingTask.setUpdatedAt(Instant.now());
                                    return Mono.just(existingTask);
                                }
                            });
                })
                .flatMap(taskRepository::save)
                .flatMap(this::enrichTaskWithUsers);
    }

    /**
     * Добавить наблюдателя в задачу
     */
    public Mono<TaskDto> addObserver(String taskId, String observerId) {
        return taskRepository.findById(taskId)
                .switchIfEmpty(Mono.error(new RuntimeException("Task not found")))
                .flatMap(task -> userService.findUserById(observerId)
                        .switchIfEmpty(Mono.error(new RuntimeException("Observer not found")))
                        .map(observer -> {
                            if (task.getObserverIds() == null) {
                                task.setObserverIds(new HashSet<>());
                            }
                            task.getObserverIds().add(observerId);
                            task.setUpdatedAt(Instant.now());
                            return task;
                        }))
                .flatMap(taskRepository::save)
                .flatMap(this::enrichTaskWithUsers);
    }

    /**
     * Удалить задачу по ID
     */
    public Mono<Void> deleteById(String id) {
        return taskRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Task not found")))
                .flatMap(taskRepository::delete);
    }

    /**
     * Обогатить задачу вложенными сущностями пользователей
     */
    private Mono<TaskDto> enrichTaskWithUsers(Task task) {
        return userService.findUserById(task.getAuthorId())
                .switchIfEmpty(Mono.error(new RuntimeException("Author not found with ID: " + task.getAuthorId())))
                .flatMap(author -> {
                    // Получаем исполнителя, если он есть
                    Mono<User> assigneeMono = (task.getAssigneeId() != null && !task.getAssigneeId().isEmpty()) 
                        ? userService.findUserById(task.getAssigneeId())
                            .switchIfEmpty(Mono.just((User) null))
                        : Mono.just((User) null);
                    
                    // Получаем наблюдателей
                    Flux<User> observersFlux = (task.getObserverIds() != null && !task.getObserverIds().isEmpty())
                        ? Flux.fromIterable(task.getObserverIds())
                            .flatMap(userService::findUserById)
                            .onErrorResume(throwable -> {
                                System.err.println("Error loading observer: " + throwable.getMessage());
                                return Flux.empty();
                            })
                        : Flux.empty();
                    
                    return assigneeMono.flatMap(assignee -> 
                        observersFlux.collectList().map(observers -> {
                            TaskDto taskDto = taskMapper.toDto(task);
                            taskDto.setAuthor(userMapper.toDto(author));
                            if (assignee != null) {
                                taskDto.setAssignee(userMapper.toDto(assignee));
                            }
                            taskDto.setObservers(observers.stream()
                                    .map(userMapper::toDto)
                                    .collect(java.util.stream.Collectors.toSet()));
                            return taskDto;
                        })
                    );
                })
                .onErrorResume(throwable -> {
                    System.err.println("Error enriching task: " + throwable.getMessage());
                    // Возвращаем задачу без вложенных сущностей
                    TaskDto taskDto = taskMapper.toDto(task);
                    return Mono.just(taskDto);
                });
    }
}
