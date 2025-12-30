# Abhash - Full Stack Application

A professional networking platform built with Spring Boot microservices and React TypeScript frontend.

## 📋 Table of Contents

- [Architecture Overview](#architecture-overview)
- [Prerequisites](#prerequisites)
- [Quick Start](#quick-start)
- [Backend Setup](#backend-setup)
- [Frontend Setup](#frontend-setup)
- [API Documentation](#api-documentation)
- [Troubleshooting](#troubleshooting)

## 🏗 Architecture Overview

```
┌─────────────────────────────────────────────────────────────────┐
│                        Frontend (React)                         │
│                      http://localhost:3000                       │
└─────────────────────────────────────────────────────────────────┘
                                │
                                ▼
┌─────────────────────────────────────────────────────────────────┐
│                    API Gateway (Spring Cloud)                    │
│                      http://localhost:2001                       │
│                                                                  │
│  Routes:                                                         │
│  • /users/**      → UserMS                                       │
│  • /contents/**   → ContentMS                                    │
│  • /networks/**   → NetworkMS                                    │
│  • /recruitments/** → RecruitmentMS                              │
└─────────────────────────────────────────────────────────────────┘
                                │
         ┌──────────┬──────────┼──────────┬──────────┐
         ▼          ▼          ▼          ▼          ▼
┌─────────────┐ ┌─────────────┐ ┌─────────────┐ ┌─────────────┐
│   UserMS    │ │  ContentMS  │ │  NetworkMS  │ │RecruitmentMS│
│  :8001      │ │  :8002      │ │  :8003      │ │  :8004      │
└─────────────┘ └─────────────┘ └─────────────┘ └─────────────┘
         │              │              │              │
         └──────────────┴──────────────┴──────────────┘
                                │
                                ▼
                    ┌─────────────────────┐
                    │   MySQL Database    │
                    │     :3306           │
                    └─────────────────────┘
```

## 📦 Prerequisites

Before running the application, ensure you have the following installed:

### Required Software

| Software | Version | Download |
|----------|---------|----------|
| Java JDK | 21+ | [Download](https://adoptium.net/) |
| Node.js | 18+ | [Download](https://nodejs.org/) |
| MySQL | 8.0+ | [Download](https://dev.mysql.com/downloads/) |
| Maven | 3.9+ | [Download](https://maven.apache.org/) |
| Consul (Optional) | 1.15+ | [Download](https://www.consul.io/) |

### Verify Installation

```bash
# Check Java version
java -version

# Check Node.js version
node --version

# Check npm version
npm --version

# Check Maven version
mvn --version

# Check MySQL version
mysql --version
```

## 🚀 Quick Start

### One-Command Start (All Services)

```bash
# From the project root directory
./start-all.sh  # Unix/Mac
# or
start-all.bat   # Windows
```

### Manual Start (Step by Step)

#### 1. Start MySQL Database

```bash
# Start MySQL service
# On macOS:
brew services start mysql

# On Linux:
sudo systemctl start mysql

# On Windows:
net start mysql
```

#### 2. Create Databases

```sql
-- Connect to MySQL
mysql -u root -p

-- Create databases
CREATE DATABASE IF NOT EXISTS linkedin_user_db;
CREATE DATABASE IF NOT EXISTS linkedin_content;
CREATE DATABASE IF NOT EXISTS linkedIn_network_db;
CREATE DATABASE IF NOT EXISTS linkedin_recruitment_db;

-- Verify databases
SHOW DATABASES;
```

#### 3. Start Backend Services

Open separate terminal windows for each service:

```bash
# Terminal 1: Start Gateway (Port 2001)
cd backend/GatewayMS
./mvnw spring-boot:run

# Terminal 2: Start UserMS (Port 8001)
cd backend/UserMS
./mvnw spring-boot:run

# Terminal 3: Start ContentMS (Port 8002)
cd backend/ContentMS
./mvnw spring-boot:run

# Terminal 4: Start NetworkMS (Port 8003)
cd backend/NetworkMS
./mvnw spring-boot:run

# Terminal 5: Start RecruitmentMS (Port 8004)
cd backend/RecruitmentMS
./mvnw spring-boot:run
```

#### 4. Start Frontend

```bash
# Terminal 6: Start React Frontend (Port 3000)
cd frontend
npm install
npm start
```

#### 5. Access the Application

Open your browser and navigate to: **http://localhost:3000**

## 🔧 Backend Setup

### Service Ports

| Service | Port | Description |
|---------|------|-------------|
| GatewayMS | 2001 | API Gateway - Entry point for all requests |
| UserMS | 8001 | User management, authentication |
| ContentMS | 8002 | Posts, articles, media content |
| NetworkMS | 8003 | Connections, network management |
| RecruitmentMS | 8004 | Jobs, applications, recruitment |

### Database Configuration

Each microservice connects to MySQL. Update credentials in each service's `application.yml`:

```yaml
# Example: backend/UserMS/src/main/resources/application.yml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/linkedin_user_db
    username: root
    password: your_password
```

### Build Individual Services

```bash
# Build UserMS
cd backend/UserMS
./mvnw clean package -DskipTests

# Build ContentMS
cd backend/ContentMS
./mvnw clean package -DskipTests

# Build NetworkMS
cd backend/NetworkMS
./mvnw clean package -DskipTests

# Build RecruitmentMS
cd backend/RecruitmentMS
./mvnw clean package -DskipTests

# Build GatewayMS
cd backend/GatewayMS
./mvnw clean package -DskipTests
```

### Run with JAR Files

```bash
# After building, run with:
java -jar target/*.jar
```

## 💻 Frontend Setup

### Install Dependencies

```bash
cd frontend
npm install
```

### Environment Variables

Create or modify `.env.local` file:

```bash
# API Gateway URL
REACT_APP_API_URL=http://localhost:2001

# Environment
REACT_APP_ENV=development

# Enable mock data when backend is unavailable
REACT_APP_ENABLE_MOCK_DATA=false
```

### Available Scripts

```bash
# Start development server
npm start

# Run tests
npm test

# Build for production
npm run build

# Eject (irreversible)
npm run eject
```

### Production Build

```bash
# Create optimized production build
npm run build

# Serve the build locally
npx serve -s build
```

## 📖 API Documentation

### API Gateway Endpoints

All requests go through the API Gateway at `http://localhost:2001`

#### User Service (`/users`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/users/register` | Register new user |
| POST | `/users/login` | User login |
| GET | `/users/profile/{userId}` | Get user profile |
| PUT | `/users/profile/{userId}` | Update user profile |
| GET | `/users` | Get all users |

#### Content Service (`/contents`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/contents` | Get all posts |
| GET | `/contents/{id}` | Get post by ID |
| POST | `/contents` | Create new post |
| PUT | `/contents/{id}` | Update post |
| DELETE | `/contents/{id}` | Delete post |

#### Network Service (`/networks`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/networks/connections/{userId}` | Get user connections |
| POST | `/networks/connect` | Send connection request |
| POST | `/networks/accept` | Accept connection |
| POST | `/networks/reject` | Reject connection |

#### Recruitment Service (`/recruitments`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/recruitments/jobs` | Get all jobs |
| GET | `/recruitments/jobs/{id}` | Get job by ID |
| POST | `/recruitments/jobs` | Create job posting |
| POST | `/recruitments/jobs/{id}/apply` | Apply for job |

### Example API Calls

```bash
# Register a new user
curl -X POST http://localhost:2001/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@example.com",
    "password": "password123"
  }'

# Login
curl -X POST http://localhost:2001/users/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "password": "password123"
  }'

# Get all jobs
curl http://localhost:2001/recruitments/jobs
```

## 🔍 Troubleshooting

### Common Issues

#### Port Already in Use

```bash
# Find process using port (e.g., 3000)
lsof -i :3000

# Kill the process
kill -9 <PID>
```

#### MySQL Connection Failed

1. Ensure MySQL is running
2. Verify credentials in `application.yml`
3. Check if database exists

```bash
# Check MySQL status
brew services list | grep mysql  # macOS
systemctl status mysql           # Linux
```

#### CORS Errors

The Gateway has CORS configured for `localhost:3000`. If using a different port:

1. Update `CorsConfig.java` in GatewayMS
2. Rebuild and restart Gateway

#### Node Modules Issues

```bash
# Clear npm cache and reinstall
cd frontend
rm -rf node_modules package-lock.json
npm cache clean --force
npm install
```

### Logs Location

- **Backend Services**: `backend/{service}/log/`
- **Frontend**: Browser console (F12 → Console)

### Health Checks

```bash
# Check Gateway health
curl http://localhost:2001/actuator/health

# Check individual services
curl http://localhost:8001/actuator/health  # UserMS
curl http://localhost:8002/actuator/health  # ContentMS
curl http://localhost:8003/actuator/health  # NetworkMS
curl http://localhost:8004/actuator/health  # RecruitmentMS
```

## 📝 Development Tips

### Hot Reload

- **Frontend**: Automatic with `npm start`
- **Backend**: Use Spring DevTools or restart manually

### IDE Setup

- **Backend**: IntelliJ IDEA or VS Code with Java extensions
- **Frontend**: VS Code with ES7 React snippets

### Testing

```bash
# Backend tests
cd backend/UserMS
./mvnw test

# Frontend tests
cd frontend
npm test
```

---

## 📄 License

This project is for educational purposes.

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit changes
4. Push to branch
5. Open a Pull Request
