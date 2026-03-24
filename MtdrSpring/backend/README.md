# My Todo List — Spring Boot Backend

A **Clean Architecture** Spring Boot backend for managing todo items, with a **Telegram Bot** interface and **REST API**. Built for the TC3004B course at Tecnológico de Monterrey.

## 🏗️ Architecture

```
src/main/java/com/springboot/MyToDoList/
├── domain/           ← Entities, Use Cases, Repository Interface
├── application/      ← DTOs, TodoService
├── infrastructure/   ← JPA Persistence, Telegram Bot, Config
└── presentation/     ← REST Controller, Exception Handler
```

## 🎯 Design Patterns

| Pattern | Type | Implementation |
|---------|------|----------------|
| **Builder** | Creational | `TodoItem.Builder` — flexible object construction |
| **Adapter** | Structural | `TodoRepositoryImpl` (DB), `TelegramBotAdapter` (API) |
| **Template Method** | Behavioral | `TodoCommand` → `AddTodoCommand`, `DeleteTodoCommand`, `CompleteTodoCommand` |
| **State** | Behavioral | `TodoItemState` → `PendingState`, `InProgressState`, `DoneState` |

## 📋 REST API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/todolist` | List all todos |
| POST | `/todolist` | Create a new todo |
| PUT | `/todolist/{id}` | Update a todo |
| DELETE | `/todolist/{id}` | Delete a todo |
| PUT | `/todolist/{id}/done` | Mark as done |
| PUT | `/todolist/{id}/undone` | Revert to pending |

## 🤖 Telegram Bot Commands

| Command | Description |
|---------|-------------|
| `/start` | Welcome message + command list |
| `/todolist` | List all current todos |
| `/addtodo` | Add a new todo |
| `/deletetodo` | Delete a todo by ID |
| `/done` | Mark a todo as completed |

## 🚀 Quick Start (Local Development)

### Prerequisites
- Java 22 (JDK 22)
- Maven 3.9+
- Docker Desktop (for containerized deployment)

### 1. Clone & Configure

```bash
cd MtdrSpring/backend/
```

Edit `src/main/resources/application.properties`:
```properties
# Telegram Bot (from @BotFather)
telegram.bot.token=YOUR_BOT_TOKEN
telegram.bot.name=YOUR_BOT_NAME
```

### 2. Build & Run with Maven

```bash
# Compile
mvn compile

# Run tests
mvn test

# Package JAR
mvn package

# Run locally (H2 in-memory database)
mvn spring-boot:run
```

The app will start at: `http://localhost:8080`

### 3. Test the REST API

```bash
# List all todos
curl http://localhost:8080/todolist

# Create a todo
curl -X POST http://localhost:8080/todolist \
  -H "Content-Type: application/json" \
  -d '{"description": "Buy groceries"}'

# Mark as done
curl -X PUT http://localhost:8080/todolist/1/done

# Delete
curl -X DELETE http://localhost:8080/todolist/1
```

## 🐳 Docker Deployment

### Build & Run

```bash
# Build the Docker image
docker build -t mytodolist .

# Run the container
docker run -p 8080:8080 mytodolist
```

### With Oracle Wallet (Production)

1. Place the Oracle Wallet in `MtdrSpring/backend/wallet/`
2. Update `application.properties` (uncomment Oracle config, comment H2)
3. Set environment variables:

```bash
# Source environment variables
source env.sh

# Build and run with Docker
docker build -t mytodolist .
docker run -p 8080:8080 \
  -e DB_PASSWORD=$DB_PASSWORD \
  -v $(pwd)/wallet:/app/wallet \
  mytodolist
```

## 🧪 Running Tests

```bash
mvn test
```

All use cases are covered with JUnit 5 + Mockito unit tests.

## 📦 Maven Build Cycle

```bash
mvn compile      # 1. Compile the project
mvn package      # 2. Generate the JAR
docker build .   # 3. Build the Docker image
docker run ...   # 4. Deploy the container
```

## 🛠️ Tech Stack

- **Java 22** (JDK 22)
- **Spring Boot 3.4**
- **Spring Data JPA** (H2 / Oracle)
- **Maven**
- **Telegram Bot API** (telegrambots 6.9)
- **JUnit 5 + Mockito**
- **Docker**

## 📝 License

This project is part of the TC3004B course at Tecnológico de Monterrey.
