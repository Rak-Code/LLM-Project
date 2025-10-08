# 🚀 Llama-Project - Complete Product Specification

## 📋 Table of Contents
1. [Product Overview](#product-overview)
2. [Technical Architecture](#technical-architecture)
3. [Features & Capabilities](#features--capabilities)
4. [API Documentation](#api-documentation)
5. [Security & Authentication](#security--authentication)
6. [Setup & Configuration](#setup--configuration)
7. [Testing Guide](#testing-guide)
8. [Deployment](#deployment)

---

## 🎯 Product Overview

### Product Name
**Llama-Project** - Spring Boot LLM Integration Platform

### Version
v1.0.0

### Description
A secure, enterprise-grade Spring Boot application that provides seamless integration with Ollama LLM services through RESTful APIs. The platform offers JWT-based authentication, role-based access control, and comprehensive LLM chat capabilities.

### Target Audience
- Developers requiring LLM integration in enterprise applications
- Organizations needing secure AI-powered chat interfaces
- Teams building conversational AI applications

### Key Benefits
- 🔐 **Enterprise Security**: JWT authentication with RBAC
- ⚡ **High Performance**: Optimized for concurrent LLM requests
- 🛠️ **Easy Integration**: Simple RESTful API design
- 📊 **Comprehensive Monitoring**: Built-in health checks and logging
- 🔧 **Production Ready**: Error handling, validation, and documentation

---

## 🏗️ Technical Architecture

### Technology Stack

#### Backend Framework
- **Spring Boot 3.5.6** - Main application framework
- **Java 21** - Programming language
- **Maven** - Build and dependency management

#### Security Components
- **Spring Security** - Authentication and authorization
- **JWT (JSON Web Tokens)** - Stateless authentication
- **BCrypt** - Password encryption (strength 12)

#### Database & Persistence
- **MySQL 8** - Primary database
- **Spring Data JPA** - Data access layer
- **Hibernate** - ORM framework

#### External Integrations
- **Ollama API** - LLM service integration
- **RestTemplate** - HTTP client for external APIs

#### Development Tools
- **Lombok** - Code generation
- **SLF4J + Logback** - Logging framework
- **SpringDoc OpenAPI** - API documentation

### System Architecture

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Frontend      │    │  Spring Boot    │    │     Ollama      │
│  (React/Angular)│◄──►│  Application    │◄──►│    LLM Server   │
│                 │    │                 │    │                 │
│ - React Client  │    │ - REST APIs     │    │ - Llama2        │
│ - JWT Storage   │    │ - JWT Auth      │    │ - Mistral       │
│ - API Consumer  │    │ - Business Logic│    │ - CodeLlama     │
└─────────────────┘    │ - Data Layer    │    └─────────────────┘
                       └─────────────────┘
                              │
                       ┌─────────────────┐
                       │     MySQL       │
                       │   Database      │
                       │                 │
                       │ - Users         │
                       │ - Roles         │
                       │ - Audit Logs    │
                       └─────────────────┘
```

### Directory Structure

```
Llama-Project/
├── src/main/java/com/company/backend/
│   ├── config/           # Configuration classes
│   │   ├── SecurityConfig.java
│   │   ├── RestTemplateConfig.java
│   │   └── DataInitializer.java
│   ├── controller/       # REST controllers
│   │   ├── AuthController.java
│   │   ├── UserController.java
│   │   └── LlmController.java      # 🆕 LLM endpoints
│   ├── dto/             # Data Transfer Objects
│   │   ├── ChatRequest.java       # 🆕 LLM request DTO
│   │   ├── ChatResponse.java      # 🆕 LLM response DTO
│   │   ├── LoginRequest.java
│   │   └── UserResponse.java
│   ├── entity/          # JPA entities
│   │   ├── User.java
│   │   └── Role.java              # 🆕 Simplified to 2 roles
│   ├── repository/      # Data repositories
│   │   └── UserRepository.java
│   ├── service/         # Business logic
│   │   ├── AuthService.java
│   │   ├── UserService.java       # 🆕 Updated for 2 roles
│   │   └── LlmService.java        # 🆕 LLM service
│   └── util/            # Utility classes
│       └── JwtUtil.java
├── src/main/resources/
│   └── application.properties     # 🆕 Added Ollama config
└── PRODUCT_SPECIFICATION.md      # 📋 This document
```

---

## ✨ Features & Capabilities

### 🔐 Authentication & Authorization
- **JWT-based Authentication**: Stateless token-based auth
- **Role-Based Access Control**: USER and ADMIN roles
- **Password Security**: BCrypt encryption with strength 12
- **Session Management**: Configurable token expiration

### 🤖 LLM Integration Features
- **Multi-Model Support**: Llama2, Mistral, CodeLlama integration
- **Chat Completion**: Real-time conversation with LLMs
- **Health Monitoring**: Ollama server availability checks
- **Model Management**: List and query available models
- **Error Handling**: Comprehensive error responses
- **Request Validation**: Input sanitization and validation

### 📊 Monitoring & Logging
- **Structured Logging**: Detailed request/response logging
- **Health Endpoints**: System and LLM service health checks
- **Performance Metrics**: Request timing and success rates
- **Error Tracking**: Detailed error reporting and debugging

### 🔧 Developer Experience
- **OpenAPI Documentation**: Auto-generated Swagger UI
- **Code Quality**: Lombok for clean code generation
- **Hot Reloading**: Spring Boot DevTools support
- **Testing Support**: Comprehensive test data setup

---

## 📚 API Documentation

### Base URL
```
http://localhost:8081
```

### Authentication Endpoints

#### 1. User Registration
```http
POST /api/auth/register
Content-Type: application/json

{
  "username": "testuser",
  "email": "user@example.com",
  "password": "password123",
  "fullName": "Test User",
  "phoneNumber": "+1234567890"
}
```

**Response:**
```json
{
  "success": true,
  "message": "User registered successfully",
  "data": {
    "id": 1,
    "username": "testuser",
    "email": "user@example.com",
    "fullName": "Test User",
    "roles": ["ROLE_USER"],
    "status": "ACTIVE"
  }
}
```

#### 2. User Login
```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "testuser",
  "password": "password123"
}
```

**Response:**
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "accessToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "refreshToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "tokenType": "Bearer",
    "expiresIn": 86400,
    "user": {
      "id": 1,
      "username": "testuser",
      "email": "user@example.com",
      "roles": ["ROLE_USER"]
    }
  }
}
```

### 🤖 LLM Integration Endpoints

#### 3. Chat Completion
```http
POST /api/llm/chat
Authorization: Bearer YOUR_JWT_TOKEN
Content-Type: application/json

{
  "model": "llama2",
  "messages": [
    {
      "role": "user",
      "content": "Tell me a short, clean, one-line joke."
    }
  ],
  "stream": false
}
```

**Response:**
```json
{
  "model": "llama2",
  "created_at": "2024-01-15T10:30:00.000Z",
  "message": {
    "role": "assistant",
    "content": "Why don't scientists trust atoms? Because they make up everything!"
  },
  "done": true,
  "total_duration": 1500000000,
  "eval_count": 15,
  "eval_duration": 1200000000
}
```

#### 4. Health Check
```http
GET /api/llm/health
Authorization: Bearer YOUR_JWT_TOKEN
```

**Response:**
```json
{
  "status": "available",
  "message": "Ollama server is running and accessible"
}
```

#### 5. Available Models (Admin Only)
```http
GET /api/llm/models
Authorization: Bearer ADMIN_JWT_TOKEN
```

**Response:**
```json
{
  "models": [
    {
      "name": "llama2",
      "modified_at": "2024-01-15T10:30:00.000Z",
      "size": 3825810846
    },
    {
      "name": "mistral",
      "modified_at": "2024-01-15T10:30:00.000Z",
      "size": 4108917024
    }
  ]
}
```

### 👤 User Management Endpoints

#### 6. Get User Profile
```http
GET /api/users/profile
Authorization: Bearer YOUR_JWT_TOKEN
```

#### 7. Update User Profile
```http
PUT /api/users/profile
Authorization: Bearer YOUR_JWT_TOKEN
Content-Type: application/json

{
  "fullName": "Updated Name",
  "phoneNumber": "+1234567890"
}
```

---

## 🔐 Security & Authentication

### Authentication Flow

1. **User Registration/Login** → JWT tokens issued
2. **Token Storage** → Client stores access & refresh tokens
3. **API Requests** → Bearer token in Authorization header
4. **Token Validation** → Server validates JWT signature
5. **Role Checking** → Server validates user permissions
6. **Response** → Authorized data returned

### Role-Based Access Control

| Role | Description | Permissions |
|------|-------------|-------------|
| **USER** | Standard user | - Access LLM chat<br>- Access health check<br>- Manage own profile |
| **ADMIN** | Administrator | - All USER permissions<br>- Access models list<br>- Manage all users<br>- System configuration |

### Security Features

- **JWT Tokens**: Stateless authentication with configurable expiration
- **Password Encryption**: BCrypt with strength 12
- **CORS Protection**: Configurable cross-origin policies
- **Input Validation**: Comprehensive request validation
- **Error Handling**: Secure error responses without information leakage

---

## ⚙️ Setup & Configuration

### Prerequisites

- **Java 21** or higher
- **MySQL 8** or higher
- **Ollama** installed and running
- **Maven 3.6** or higher

### Installation Steps

1. **Clone Repository**
   ```bash
   git clone <repository-url>
   cd Llama-Project
   ```

2. **Configure Database**
   ```bash
   # Create MySQL database
   CREATE DATABASE onboarding_suite;

   # Update src/main/resources/application.properties if needed
   ```

3. **Install Ollama**
   ```bash
   # Install Ollama (Linux/Mac)
   curl -fsSL https://ollama.ai/install.sh | sh

   # Install Ollama (Windows)
   # Download from https://ollama.ai/download
   ```

4. **Pull LLM Models**
   ```bash
   # Pull Llama2 model
   ollama pull llama2

   # Pull other models (optional)
   ollama pull mistral
   ollama pull codellama
   ```

5. **Start Ollama Server**
   ```bash
   ollama serve
   ```

6. **Build and Run Application**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

### Configuration Files

#### application.properties
```properties
# Server Configuration
server.port=8081
spring.application.name=backend

# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/onboarding_suite
spring.datasource.username=root
spring.datasource.password=root

# JWT Configuration
jwt.secret=8a76f4b22fcb9249af09a3b8e3b31ff93a4b7c1d9a6f8e2c5d9e7b6c3a9f5e12
jwt.expiration=86400000
jwt.refresh.expiration=604800000

# Ollama Configuration
ollama.base-url=http://localhost:11434
ollama.default-model=llama2
ollama.timeout=30000
```

---

## 🧪 Testing Guide

### Manual Testing

#### Using cURL

1. **Register User**
   ```bash
   curl -X POST "http://localhost:8081/api/auth/register" \
     -H "Content-Type: application/json" \
     -d '{
       "username": "testuser",
       "email": "test@example.com",
       "password": "password123",
       "fullName": "Test User"
     }'
   ```

2. **Login**
   ```bash
   curl -X POST "http://localhost:8081/api/auth/login" \
     -H "Content-Type: application/json" \
     -d '{
       "username": "testuser",
       "password": "password123"
     }'
   ```

3. **Test LLM Chat**
   ```bash
   curl -X POST "http://localhost:8081/api/llm/chat" \
     -H "Authorization: Bearer YOUR_JWT_TOKEN" \
     -H "Content-Type: application/json" \
     -d '{
       "model": "llama2",
       "messages": [
         {
           "role": "user",
           "content": "Hello! Tell me about yourself."
         }
       ]
     }'
   ```

#### Using Postman

1. **Import Postman Collection** (See API_TESTING.md)
2. **Set Environment Variables**:
   - `baseUrl`: http://localhost:8081
   - `jwtToken`: [Your JWT token]
3. **Execute Requests** in the order specified

### Automated Testing

#### Unit Tests
```bash
mvn test
```

#### Integration Tests
```bash
mvn verify
```

### Health Check Endpoints

- **Application Health**: http://localhost:8081/actuator/health
- **LLM Service Health**: http://localhost:8081/api/llm/health
- **Database Health**: Monitored via application logs

---

## 🚀 Deployment

### Production Deployment

#### Environment Variables
```bash
# Database
DB_URL=jdbc:mysql://prod-db:3306/llama_prod
DB_USERNAME=llama_user
DB_PASSWORD=secure_password

# JWT
JWT_SECRET=your-256-bit-secret
JWT_EXPIRATION=3600000

# Ollama
OLLAMA_URL=http://ollama-prod:11434

# Server
SERVER_PORT=8080
```

#### Docker Deployment
```dockerfile
FROM openjdk:21-jre-slim
COPY target/backend-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java","-jar","/app.jar"]
```

#### Docker Compose
```yaml
version: '3.8'
services:
  app:
    build: .
    ports:
      - "8081:8081"
    environment:
      - SPRING_PROFILES_ACTIVE=prod
    depends_on:
      - mysql
      - ollama

  mysql:
    image: mysql:8
    environment:
      - MYSQL_ROOT_PASSWORD=root
      - MYSQL_DATABASE=llama_prod

  ollama:
    image: ollama/ollama
    # Configure as needed
```

### Monitoring & Maintenance

#### Log Monitoring
- Application logs: `logs/application.log`
- Monitor for errors and performance metrics
- Set up log rotation for production

#### Performance Optimization
- Connection pooling for database
- HTTP client optimization for Ollama
- Caching strategies for frequently used models

#### Backup Strategy
- Database backups: Daily automated backups
- Configuration backups: Version control
- Log archiving: Weekly log rotation

---

## 📞 Support & Documentation

### API Documentation
- **Swagger UI**: http://localhost:8081/swagger-ui.html
- **OpenAPI Spec**: http://localhost:8081/v3/api-docs

### Troubleshooting

#### Common Issues

1. **Ollama Connection Failed**
   - Verify Ollama is running on port 11434
   - Check network connectivity
   - Review Ollama server logs

2. **JWT Token Invalid**
   - Check token expiration
   - Verify token format (Bearer prefix)
   - Regenerate token if necessary

3. **Database Connection Error**
   - Verify MySQL is running
   - Check database credentials
   - Ensure database exists

### Version History

| Version | Date | Changes |
|---------|------|---------|
| **1.0.0** | 2024-01-15 | - Initial LLM integration<br>- JWT authentication<br>- Role-based access control<br>- Comprehensive API documentation |

---

## 📋 Conclusion

The Llama-Project provides a robust, secure, and scalable platform for integrating LLM capabilities into enterprise applications. With comprehensive security features, detailed documentation, and production-ready architecture, it serves as an excellent foundation for AI-powered applications.

For questions, issues, or contributions, please refer to the project repository or contact the development team.

**🚀 Ready for Production Use!**

---

*Document Version: 1.0.0*
*Last Updated: January 15, 2024*
*Author: Senior Java Developer*
