# Backend Microservices Documentation

This document provides detailed information about the backend microservices architecture.

## 🏗 Architecture

The backend follows a microservices architecture with Spring Cloud Gateway as the API gateway and Consul for service discovery.

```
                    ┌─────────────────────────────┐
                    │        Consul Server        │
                    │    (Service Discovery)      │
                    └─────────────────────────────┘
                                 │
         ┌───────────────────────┼───────────────────────┐
         │                       │                       │
         ▼                       ▼                       ▼
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   API Gateway   │    │   Microservice  │    │   Microservice  │
│    (Port 2001)  │    │   (UserMS etc)  │    │   (ContentMS)   │
└─────────────────┘    └─────────────────┘    └─────────────────┘
```

## 📦 Microservices

### 1. GatewayMS (API Gateway)

**Port:** 2001

The entry point for all client requests. Provides routing, load balancing, and CORS handling.

#### Responsibilities:
- Route requests to appropriate microservices
- Handle CORS for frontend communication
- Load balance across service instances

#### Configuration:
```yaml
# backend/GatewayMS/src/main/resources/application.yml
server:
  port: 2001

spring:
  cloud:
    gateway:
      routes:
        - id: UserMS
          uri: lb://UserMS
          predicates:
            - Path=/users/**
        - id: ContentMS
          uri: lb://ContentMS
          predicates:
            - Path=/contents/**
        - id: NetworkMS
          uri: lb://NetworkMS
          predicates:
            - Path=/networks/**
        - id: RecruitmentMS
          uri: lb://RecruitmentMS
          predicates:
            - Path=/recruitments/**
```

---

### 2. UserMS (User Service)

**Port:** 8001

Manages user authentication, registration, and profile management.

#### API Endpoints:

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| POST | `/users/register` | Register new user | `UserRegistrationDTO` |
| POST | `/users/login` | User login | `LoginDTO` |
| GET | `/users/profile/{userId}` | Get user profile | - |
| PUT | `/users/profile/{userId}` | Update profile | `ProfileUpdateDTO` |
| GET | `/users` | Get all users | - |

#### DTOs:

**UserRegistrationDTO:**
```json
{
  "firstName": "string",
  "lastName": "string",
  "email": "string",
  "password": "string",
  "phone": "string"
}
```

**LoginDTO:**
```json
{
  "email": "string",
  "password": "string"
}
```

**ProfileUpdateDTO:**
```json
{
  "firstName": "string",
  "lastName": "string",
  "headline": "string",
  "bio": "string",
  "location": "string"
}
```

#### Database:
- Database: `linkedin_user_db`
- Tables: `users`, `user_profiles`

---

### 3. ContentMS (Content Service)

**Port:** 8002

Manages posts, articles, and content shared by users.

#### API Endpoints:

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/contents` | Get all posts |
| GET | `/contents/{id}` | Get post by ID |
| POST | `/contents` | Create new post |
| PUT | `/contents/{id}` | Update post |
| DELETE | `/contents/{id}` | Delete post |
| GET | `/contents/user/{userId}` | Get user's posts |
| POST | `/contents/{id}/like` | Like a post |
| DELETE | `/contents/{id}/like` | Unlike a post |

#### Database:
- Database: `linkedin_content`
- Tables: `contents`, `likes`, `comments`

---

### 4. NetworkMS (Network Service)

**Port:** 8003

Manages user connections and networking features.

#### API Endpoints:

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/networks/connections/{userId}` | Get user's connections |
| POST | `/networks/connect` | Send connection request |
| POST | `/networks/disconnect` | Remove connection |
| GET | `/networks/suggestions/{userId}` | Get connection suggestions |
| GET | `/networks/pending/{userId}` | Get pending requests |
| POST | `/networks/accept` | Accept connection |
| POST | `/networks/reject` | Reject connection |

#### Database:
- Database: `linkedIn_network_db`
- Tables: `connections`, `connection_requests`

---

### 5. RecruitmentMS (Recruitment Service)

**Port:** 8004

Manages job postings, applications, and recruitment processes.

#### API Endpoints:

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/recruitments/jobs` | Get all jobs |
| GET | `/recruitments/jobs/{id}` | Get job by ID |
| POST | `/recruitments/jobs` | Create job posting |
| PUT | `/recruitments/jobs/{id}` | Update job |
| DELETE | `/recruitments/jobs/{id}` | Delete job |
| POST | `/recruitments/jobs/{id}/apply` | Apply for job |
| GET | `/recruitments/applications/{userId}` | Get user applications |
| GET | `/recruitments/jobs/search` | Search jobs |

#### Database:
- Database: `linkedin_recruitment_db`
- Tables: `jobs`, `job_applications`, `companies`

---

## 🔐 Security

### Circuit Breaker Pattern

Each service implements circuit breaker pattern using Resilience4j for fault tolerance.

```yaml
resilience4j:
  circuitbreaker:
    instances:
      serviceName:
        slidingWindowSize: 10
        minimumNumberOfCalls: 5
        failureRateThreshold: 50
        waitDurationInOpenState: 60s
```

### CORS Configuration

CORS is configured in the Gateway service:

```java
@Configuration
public class CorsConfig {
    @Bean
    public CorsWebFilter corsWebFilter() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(Arrays.asList("http://localhost:3000"));
        config.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);
        // ...
    }
}
```

---

## 🗄 Database Setup

### Create Databases

```sql
-- MySQL Setup
CREATE DATABASE IF NOT EXISTS linkedin_user_db;
CREATE DATABASE IF NOT EXISTS linkedin_content;
CREATE DATABASE IF NOT EXISTS linkedIn_network_db;
CREATE DATABASE IF NOT EXISTS linkedin_recruitment_db;

-- Grant permissions
GRANT ALL PRIVILEGES ON linkedin_user_db.* TO 'root'@'localhost';
GRANT ALL PRIVILEGES ON linkedin_content.* TO 'root'@'localhost';
GRANT ALL PRIVILEGES ON linkedIn_network_db.* TO 'root'@'localhost';
GRANT ALL PRIVILEGES ON linkedin_recruitment_db.* TO 'root'@'localhost';
FLUSH PRIVILEGES;
```

### Database Connection

Update each service's `application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/database_name
    username: root
    password: your_password
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
```

---

## 🚀 Running Services

### Individual Service

```bash
cd backend/UserMS
./mvnw spring-boot:run
```

### With Specific Profile

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

### Build JAR

```bash
./mvnw clean package -DskipTests
java -jar target/*.jar
```

---

## 📊 Monitoring

### Actuator Endpoints

Each service exposes actuator endpoints:

- `/actuator/health` - Health check
- `/actuator/info` - Application info
- `/actuator/metrics` - Metrics

### Health Check Script

```bash
#!/bin/bash
services=("2001:Gateway" "8001:UserMS" "8002:ContentMS" "8003:NetworkMS" "8004:RecruitmentMS")

for service in "${services[@]}"; do
  port="${service%%:*}"
  name="${service##*:}"
  if curl -s "http://localhost:$port/actuator/health" | grep -q '"status":"UP"'; then
    echo "✓ $name is healthy"
  else
    echo "✗ $name is down"
  fi
done
```

---

## 🔧 Development

### Prerequisites

- Java 21+
- Maven 3.9+
- MySQL 8.0+
- Consul (optional, for service discovery)

### IDE Setup

1. Import as Maven project
2. Enable annotation processing for Lombok
3. Configure JDK 21

### Testing

```bash
# Run tests
./mvnw test

# Run with coverage
./mvnw test jacoco:report
```

---

## 📝 API Response Format

All APIs follow a consistent response format:

```json
{
  "success": true,
  "message": "Operation completed successfully",
  "data": { ... },
  "timestamp": "2024-12-30T00:00:00Z"
}
```

Error Response:
```json
{
  "success": false,
  "message": "Error description",
  "data": null,
  "errors": ["field: error message"]
}
```
