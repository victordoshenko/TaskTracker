# Task Tracker - Приложение для управления задачами

## Описание

Приложение "Трекер задач" реализовано с использованием Spring WebFlux и MongoDB в реактивной парадигме. Приложение предоставляет REST API для управления пользователями и задачами.

## Технологии

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring WebFlux** (реактивное программирование)
- **Spring Data MongoDB Reactive**
- **MongoDB 7.0**
- **MapStruct** (маппинг объектов)
- **Jakarta Validation** (валидация данных)
- **Docker & Docker Compose**

## Архитектура

### Сущности

#### User (Пользователь)
- `String id` - уникальный идентификатор
- `String username` - имя пользователя
- `String email` - электронная почта

#### Task (Задача)
- `String id` - уникальный идентификатор
- `String name` - название задачи
- `String description` - описание задачи
- `Instant createdAt` - дата создания
- `Instant updatedAt` - дата обновления
- `TaskStatus status` - статус задачи (TODO, IN_PROGRESS, DONE)
- `String authorId` - ID автора задачи
- `String assigneeId` - ID исполнителя задачи
- `Set<String> observerIds` - ID наблюдателей
- `User author` - объект автора (не сохраняется в БД)
- `User assignee` - объект исполнителя (не сохраняется в БД)
- `Set<User> observers` - объекты наблюдателей (не сохраняется в БД)

### API Endpoints

#### User API
- `GET /api/users` - получить всех пользователей
- `GET /api/users/{id}` - получить пользователя по ID
- `POST /api/users` - создать пользователя
- `PUT /api/users/{id}` - обновить пользователя
- `DELETE /api/users/{id}` - удалить пользователя

#### Task API
- `GET /api/tasks` - получить все задачи (с вложенными сущностями)
- `GET /api/tasks/{id}` - получить задачу по ID (с вложенными сущностями)
- `POST /api/tasks` - создать задачу
- `PUT /api/tasks/{id}` - обновить задачу
- `POST /api/tasks/{id}/observers/{observerId}` - добавить наблюдателя
- `DELETE /api/tasks/{id}` - удалить задачу

## Запуск приложения

### Предварительные требования

1. **Java 17+**
2. **Docker & Docker Compose**

### Шаги запуска

1. **Клонируйте репозиторий:**
   ```bash
   git clone <repository-url>
   cd TaskTracker
   ```

2. **Запустите MongoDB через Docker:**
   ```bash
   docker-compose up -d
   ```

3. **Запустите приложение:**
   ```bash
   .\mvnw.cmd spring-boot:run
   ```
   или
   ```bash
   mvn spring-boot:run
   ```

4. **Приложение будет доступно по адресу:**
   ```
   http://localhost:8080
   ```

## Тестирование API

### Создание пользователя
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "email": "test@example.com"
  }'
```

### Создание задачи
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test Task",
    "description": "This is a test task",
    "status": "TODO",
    "authorId": "USER_ID_HERE"
  }'
```

### Получение всех задач
```bash
curl -X GET http://localhost:8080/api/tasks
```

## Особенности реализации

### Реактивная парадигма
- Все контроллеры возвращают `Mono` или `Flux`
- Использование `Mono.zip` для объединения запросов к БД
- Реактивные репозитории MongoDB

### MapStruct маппинг
- Автоматическое преобразование между Entity и DTO
- Обработка вложенных сущностей
- Игнорирование полей, не попадающих в БД

### Валидация
- Jakarta Validation аннотации
- Валидация на уровне DTO
- Глобальная обработка исключений

### MongoDB
- Реактивные репозитории
- Автоматическое создание индексов
- Настройка через Docker Compose

## Структура проекта

```
src/
├── main/
│   ├── java/com/example/tasktracker/
│   │   ├── controller/          # REST контроллеры
│   │   ├── dto/                 # Data Transfer Objects
│   │   ├── entity/              # JPA сущности
│   │   ├── enums/               # Перечисления
│   │   ├── exception/           # Обработка исключений
│   │   ├── mapper/              # MapStruct мапперы
│   │   ├── repository/          # Репозитории
│   │   ├── service/             # Бизнес-логика
│   │   └── TaskTrackerApplication.java
│   └── resources/
│       └── application.yml      # Конфигурация
├── docker-compose.yml           # MongoDB контейнер
├── mongo-init.js               # Инициализация БД
└── pom.xml                     # Maven зависимости
```

## Мониторинг

Приложение предоставляет следующие эндпоинты для мониторинга:
- `GET /actuator/health` - состояние приложения
- `GET /actuator/info` - информация о приложении
- `GET /actuator/metrics` - метрики

## Заключение

Приложение успешно реализует все требования практической работы:
- ✅ Реактивная парадигма с Mono/Flux
- ✅ Работа с MongoDB в реактивном стиле
- ✅ MapStruct маппинг
- ✅ Полный CRUD для User и Task
- ✅ Вложенные сущности в ответах Task API
- ✅ Docker Compose для MongoDB
- ✅ Валидация данных
- ✅ Обработка исключений

Приложение готово к использованию и дальнейшему развитию.
