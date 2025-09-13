# Task Tracker - Приложение для управления задачами

## Описание

Приложение "Трекер задач" реализовано с использованием Spring WebFlux и MongoDB в реактивной парадигме. Приложение предоставляет REST API для управления пользователями и задачами.

## Технологии

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring WebFlux** (реактивное программирование)
- **Spring Security** (аутентификация и авторизация)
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
- `String password` - пароль (зашифрован)
- `Set<RoleType> roles` - роли пользователя (ROLE_USER, ROLE_MANAGER)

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

#### Auth API
- `POST /api/auth/register` - регистрация нового пользователя (публичный)

#### User API (требует аутентификации)
- `GET /api/users` - получить всех пользователей (ROLE_USER, ROLE_MANAGER)
- `GET /api/users/{id}` - получить пользователя по ID (ROLE_USER, ROLE_MANAGER)
- `POST /api/users` - создать пользователя (ROLE_USER, ROLE_MANAGER)
- `PUT /api/users/{id}` - обновить пользователя (ROLE_USER, ROLE_MANAGER)
- `DELETE /api/users/{id}` - удалить пользователя (ROLE_USER, ROLE_MANAGER)

#### Task API (требует аутентификации)
- `GET /api/tasks` - получить все задачи (ROLE_USER, ROLE_MANAGER)
- `GET /api/tasks/{id}` - получить задачу по ID (ROLE_USER, ROLE_MANAGER)
- `POST /api/tasks` - создать задачу (ROLE_MANAGER)
- `PUT /api/tasks/{id}` - обновить задачу (ROLE_MANAGER)
- `POST /api/tasks/{id}/observers/{observerId}` - добавить наблюдателя (ROLE_USER, ROLE_MANAGER)
- `DELETE /api/tasks/{id}` - удалить задачу (ROLE_MANAGER)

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

### Регистрация пользователя
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "email": "test@example.com",
    "password": "password123",
    "roles": ["ROLE_USER"]
  }'
```

### Аутентификация
Приложение использует HTTP Basic аутентификацию. Все запросы к защищенным эндпоинтам должны содержать заголовок Authorization.

**Пользователи по умолчанию:**
- `user/password` - роль ROLE_USER
- `manager/password` - роль ROLE_MANAGER

### Создание задачи (требует роль MANAGER)
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -u manager:password \
  -d '{
    "name": "Test Task",
    "description": "This is a test task",
    "status": "TODO",
    "authorId": "USER_ID_HERE"
  }'
```

### Получение всех задач (требует аутентификации)
```bash
curl -X GET http://localhost:8080/api/tasks \
  -u user:password
```

### Получение всех пользователей (требует аутентификации)
```bash
curl -X GET http://localhost:8080/api/users \
  -u user:password
```

### Проверка статуса приложения
```bash
curl -X GET http://localhost:8080/
```

### Автоматическое тестирование API
Для удобства тестирования создан скрипт `test-api.sh`:

```bash
# Сделать скрипт исполняемым
chmod +x test-api.sh

# Запустить тесты
./test-api.sh
```

Скрипт автоматически протестирует:
- Публичные эндпоинты
- Регистрацию пользователя
- Аутентификацию
- Авторизацию по ролям
- Создание задач
- Эндпоинты мониторинга

## Особенности реализации

### Spring Security
- HTTP Basic аутентификация
- Ролевая авторизация (ROLE_USER, ROLE_MANAGER)
- Шифрование паролей с помощью BCrypt
- Защита всех эндпоинтов кроме регистрации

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
- ✅ Spring Security с аутентификацией и авторизацией
- ✅ Ролевая модель (ROLE_USER, ROLE_MANAGER)
- ✅ Шифрование паролей
- ✅ Защита API эндпоинтов

Приложение готово к использованию и дальнейшему развитию.
