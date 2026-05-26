# CRUD Приложение на Kotlin + Spring Boot + Docker

## О проекте

REST API приложение с полным CRUD функционалом (Create,Read, Update, Delete) для управления пользователями. Приложение упаковано в Docker и может быть запущено в любом окружении, где установлен Docker

**Стек технологий:**
- Kotlin
- Spring Boot
- Spring Data JPA
- H2 Database (in-memory)
- Gradle (Kotlin DSL)
- Docker

## Функциональность

- Создание пользователя (POST /api/users)
- Получение всех пользователей (GET /api/users)
- Получение пользователя по ID (GET /api/users/{id})
- Обновление пользователя (PUT /api/users/{id})
- Удаление пользователя (DELETE /api/users/{id})

## Модель данных

```kotlin
User {
    id: Long
    name: String
    email: String
    createdAt: LocalDateTime
}
```

## Запуск приложения

### Способ 1: Запуск через Docker

**Требования:** Docker Desktop

```bash
# 1. Собрать JAR файл
./gradlew bootJar

# 2. Собрать Docker образ
docker build -t crud-app .

# 3. Запустить контейнер
docker run -p 8080:8080 crud-app
```

Приложение будет доступно по адресу: `http://localhost:8080`

### Способ 2: Локальный запуск

**Требования:** JDK 17

```bash
# Сборка проекта
./gradlew build

# Запуск приложения
./gradlew bootRun
```

## Проверка работоспособност

### Для PowerShell

**1. Создание пользователя (POST)**

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/users" -Method Post -Body '{"name":"Ivan Petrov","email":"ivan@example.com"}' -ContentType "application/json"
```

**2. Получение всех пользователей (GET)**

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/users" -Method Get
```

**3. Получение пользователя по ID (GET)**

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/users/1" -Method Get
```

**4. Обновление пользователя (PUT)**

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/users/1" -Method Put -Body '{"name":"Ivan Sergeevich","email":"ivan.sergeevich@example.com"}' -ContentType "application/json"
```

**5. Удаление пользователя (DELETE)**

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/users/1" -Method Delete
```

### Для curl

**1. Создание пользователя (POST)**

```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"Ivan Petrov","email":"ivan@example.com"}'
```

**2. Получение всех пользователей (GET)**

```bash
curl -X GET http://localhost:8080/api/users
```

**3. Получение пользователя по ID (GET)**

```bash
curl -X GET http://localhost:8080/api/users/1
```

**4. Обновление пользователя (PUT)**

```bash
curl -X PUT http://localhost:8080/api/users/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Ivan Sergeevich","email":"ivan.sergeevich@example.com"}'
```

**5. Удаление пользователя (DELETE)**

```bash
curl -X DELETE http://localhost:8080/api/users/1
```

## Структура проекта

```
crudApp/
├── src/main/kotlin/com/example/crudapp/
│   ├── controller/UserController.kt
│   ├── service/UserService.kt
│   ├── repository/UserRepository.kt
│   ├── model/User.kt
│   └── CrudAppApplication.kt
├── src/main/resources/
│   └── application.properties
├── Dockerfile
├── build.gradle.kts
└── README.md
```

## Ссылка на репозиторий

https://github.com/slava-kalinichev/crudApp

---

Вячеслав Калиничев  
Факультетский день Т-банк 2026