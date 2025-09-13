#!/bin/bash

echo "=== Тестирование Task Tracker API ==="
echo

# Базовый URL
BASE_URL="http://localhost:8080"

echo "1. Проверка статуса приложения (публичный эндпоинт):"
curl -s "$BASE_URL/" | jq .
echo
echo

echo "2. Регистрация нового пользователя:"
curl -s -X POST "$BASE_URL/api/auth/register" \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "email": "test@example.com",
    "password": "password123",
    "roles": ["ROLE_USER"]
  }' | jq .
echo
echo

echo "3. Получение всех пользователей (с аутентификацией):"
curl -s -u user:password "$BASE_URL/api/users" | jq .
echo
echo

echo "4. Получение всех задач (с аутентификацией):"
curl -s -u user:password "$BASE_URL/api/tasks" | jq .
echo
echo

echo "5. Создание задачи (требует роль MANAGER):"
curl -s -X POST "$BASE_URL/api/tasks" \
  -H "Content-Type: application/json" \
  -u manager:password \
  -d '{
    "name": "Test Task",
    "description": "This is a test task",
    "status": "TODO",
    "authorId": "testuser"
  }' | jq .
echo
echo

echo "6. Проверка эндпоинтов мониторинга:"
curl -s "$BASE_URL/actuator/health" | jq .
echo
echo

echo "=== Тестирование завершено ==="
