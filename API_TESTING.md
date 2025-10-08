# 🧪 API Testing Guide - Llama-Project

## 📋 Complete Postman Collection & Testing Examples

This document provides comprehensive testing examples for all API endpoints in the Llama-Project. Use this guide to test the application using Postman, cURL, or any HTTP client.

---

## 🚀 Quick Start

### Environment Setup in Postman

1. **Create New Environment** in Postman
2. **Add Variables**:
   ```json
   {
     "baseUrl": "http://localhost:8081",
     "jwtToken": "",
     "adminToken": "",
     "userId": "",
     "refreshToken": ""
   }
   ```

3. **Import the Collection** using the JSON below

---

## 📚 Postman Collection JSON

```json
{
  "info": {
    "name": "Llama-Project API Collection",
    "description": "Complete API collection for Llama-Project LLM Integration Platform",
    "version": "1.0.0",
    "schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
  },
  "auth": {
    "type": "bearer",
    "bearer": [
      {
        "key": "token",
        "value": "{{jwtToken}}",
        "type": "string"
      }
    ]
  },
  "variable": [
    {
      "key": "baseUrl",
      "value": "http://localhost:8081"
    }
  ],
  "item": [
    {
      "name": "🔐 Authentication",
      "item": [
        {
          "name": "Register User",
          "request": {
            "method": "POST",
            "header": [
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"username\": \"testuser\",\n  \"email\": \"test@example.com\",\n  \"password\": \"password123\",\n  \"fullName\": \"Test User\",\n  \"phoneNumber\": \"+1234567890\"\n}"
            },
            "url": {
              "raw": "{{baseUrl}}/api/auth/register",
              "host": ["{{baseUrl}}"],
              "path": ["api", "auth", "register"]
            }
          }
        },
        {
          "name": "Login User",
          "event": [
            {
              "listen": "test",
              "script": {
                "exec": [
                  "if (pm.response.code === 200) {",
                  "    const response = pm.response.json();",
                  "    pm.collectionVariables.set('jwtToken', response.data.accessToken);",
                  "    pm.collectionVariables.set('refreshToken', response.data.refreshToken);",
                  "    console.log('JWT Token saved:', response.data.accessToken);",
                  "}"
                ]
              }
            }
          ],
          "request": {
            "method": "POST",
            "header": [
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"username\": \"testuser\",\n  \"password\": \"password123\"\n}"
            },
            "url": {
              "raw": "{{baseUrl}}/api/auth/login",
              "host": ["{{baseUrl}}"],
              "path": ["api", "auth", "login"]
            }
          }
        },
        {
          "name": "Login Admin",
          "event": [
            {
              "listen": "test",
              "script": {
                "exec": [
                  "if (pm.response.code === 200) {",
                  "    const response = pm.response.json();",
                  "    pm.collectionVariables.set('adminToken', response.data.accessToken);",
                  "    console.log('Admin Token saved:', response.data.accessToken);",
                  "}"
                ]
              }
            }
          ],
          "request": {
            "method": "POST",
            "header": [
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"username\": \"admin\",\n  \"password\": \"admin@123\"\n}"
            },
            "url": {
              "raw": "{{baseUrl}}/api/auth/login",
              "host": ["{{baseUrl}}"],
              "path": ["api", "auth", "login"]
            }
          }
        }
      ]
    },
    {
      "name": "🤖 LLM Integration",
      "item": [
        {
          "name": "Chat with Llama2",
          "request": {
            "method": "POST",
            "header": [
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"model\": \"llama2\",\n  \"messages\": [\n    {\n      \"role\": \"user\",\n      \"content\": \"Tell me a short, clean, one-line joke. Keep it funny but simple, suitable for all ages.\"\n    }\n  ],\n  \"stream\": false\n}"
            },
            "url": {
              "raw": "{{baseUrl}}/api/llm/chat",
              "host": ["{{baseUrl}}"],
              "path": ["api", "llm", "chat"]
            }
          }
        },
        {
          "name": "Chat with Mistral",
          "request": {
            "method": "POST",
            "header": [
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"model\": \"mistral\",\n  \"messages\": [\n    {\n      \"role\": \"user\",\n      \"content\": \"Explain quantum computing in simple terms.\"\n    }\n  ],\n  \"stream\": false\n}"
            },
            "url": {
              "raw": "{{baseUrl}}/api/llm/chat",
              "host": ["{{baseUrl}}"],
              "path": ["api", "llm", "chat"]
            }
          }
        },
        {
          "name": "Multi-turn Conversation",
          "request": {
            "method": "POST",
            "header": [
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"model\": \"llama2\",\n  \"messages\": [\n    {\n      \"role\": \"system\",\n      \"content\": \"You are a helpful AI assistant.\"\n    },\n    {\n      \"role\": \"user\",\n      \"content\": \"What's the weather like today?\"\n    },\n    {\n      \"role\": \"assistant\",\n      \"content\": \"I don't have access to real-time weather data, but I'd be happy to help you with something else!\"\n    },\n    {\n      \"role\": \"user\",\n      \"content\": \"Then tell me about artificial intelligence.\"\n    }\n  ],\n  \"stream\": false\n}"
            },
            "url": {
              "raw": "{{baseUrl}}/api/llm/chat",
              "host": ["{{baseUrl}}"],
              "path": ["api", "llm", "chat"]
            }
          }
        },
        {
          "name": "Code Generation Example",
          "request": {
            "method": "POST",
            "header": [
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"model\": \"codellama\",\n  \"messages\": [\n    {\n      \"role\": \"user\",\n      \"content\": \"Write a Python function to calculate fibonacci numbers.\"\n    }\n  ],\n  \"stream\": false\n}"
            },
            "url": {
              "raw": "{{baseUrl}}/api/llm/chat",
              "host": ["{{baseUrl}}"],
              "path": ["api", "llm", "chat"]
            }
          }
        },
        {
          "name": "Check LLM Health",
          "request": {
            "method": "GET",
            "url": {
              "raw": "{{baseUrl}}/api/llm/health",
              "host": ["{{baseUrl}}"],
              "path": ["api", "llm", "health"]
            }
          }
        },
        {
          "name": "Get Available Models (Admin)",
          "request": {
            "method": "GET",
            "header": [
              {
                "key": "Authorization",
                "value": "Bearer {{adminToken}}"
              }
            ],
            "url": {
              "raw": "{{baseUrl}}/api/llm/models",
              "host": ["{{baseUrl}}"],
              "path": ["api", "llm", "models"]
            }
          }
        }
      ]
    },
    {
      "name": "👤 User Management",
      "item": [
        {
          "name": "Get User Profile",
          "request": {
            "method": "GET",
            "url": {
              "raw": "{{baseUrl}}/api/users/profile",
              "host": ["{{baseUrl}}"],
              "path": ["api", "users", "profile"]
            }
          }
        },
        {
          "name": "Update User Profile",
          "request": {
            "method": "PUT",
            "header": [
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"fullName\": \"Updated Test User\",\n  \"phoneNumber\": \"+1987654321\"\n}"
            },
            "url": {
              "raw": "{{baseUrl}}/api/users/profile",
              "host": ["{{baseUrl}}"],
              "path": ["api", "users", "profile"]
            }
          }
        },
        {
          "name": "Get All Users (Admin)",
          "request": {
            "method": "GET",
            "header": [
              {
                "key": "Authorization",
                "value": "Bearer {{adminToken}}"
              }
            ],
            "url": {
              "raw": "{{baseUrl}}/api/users",
              "host": ["{{baseUrl}}"],
              "path": ["api", "users"]
            }
          }
        }
      ]
    }
  ]
}
```

---

## 🧪 Detailed Testing Examples

### Phase 1: Authentication Testing

#### Test Case 1.1: User Registration
```bash
curl -X POST "http://localhost:8081/api/auth/register" \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "email": "test@example.com",
    "password": "password123",
    "fullName": "Test User",
    "phoneNumber": "+1234567890"
  }'
```

**Expected Response:**
```json
{
  "success": true,
  "message": "User registered successfully",
  "data": {
    "id": 1,
    "username": "testuser",
    "email": "test@example.com",
    "fullName": "Test User",
    "roles": ["ROLE_USER"],
    "status": "ACTIVE"
  }
}
```

#### Test Case 1.2: User Login
```bash
curl -X POST "http://localhost:8081/api/auth/login" \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "password123"
  }'
```

**Expected Response:**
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
      "email": "test@example.com",
      "roles": ["ROLE_USER"]
    }
  }
}
```

**Save the `accessToken` for subsequent requests!**

#### Test Case 1.3: Admin Login
```bash
curl -X POST "http://localhost:8081/api/auth/login" \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin@123"
  }'
```

### Phase 2: LLM Integration Testing

#### Test Case 2.1: Basic Chat Request
```bash
curl -X POST "http://localhost:8081/api/llm/chat" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "model": "llama2",
    "messages": [
      {
        "role": "user",
        "content": "Hello! Tell me about yourself in one sentence."
      }
    ],
    "stream": false
  }'
```

**Expected Response:**
```json
{
  "model": "llama2",
  "created_at": "2024-01-15T10:30:00.000Z",
  "message": {
    "role": "assistant",
    "content": "I am Llama 2, a large language model created by Meta to assist and engage in helpful conversations."
  },
  "done": true,
  "total_duration": 1500000000,
  "eval_count": 18,
  "eval_duration": 1200000000
}
```

#### Test Case 2.2: Health Check
```bash
curl -X GET "http://localhost:8081/api/llm/health" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

**Expected Response:**
```json
{
  "status": "available",
  "message": "Ollama server is running and accessible"
}
```

#### Test Case 2.3: Get Available Models (Admin Only)
```bash
curl -X GET "http://localhost:8081/api/llm/models" \
  -H "Authorization: Bearer ADMIN_JWT_TOKEN"
```

**Expected Response:**
```json
{
  "models": [
    {
      "name": "llama2",
      "modified_at": "2024-01-15T10:30:00.000Z",
      "size": 3825810846
    }
  ]
}
```

### Phase 3: Advanced Testing Scenarios

#### Test Case 3.1: Multi-Message Conversation
```bash
curl -X POST "http://localhost:8081/api/llm/chat" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "model": "llama2",
    "messages": [
      {
        "role": "system",
        "content": "You are a helpful coding assistant."
      },
      {
        "role": "user",
        "content": "Help me write a function to reverse a string in Python."
      }
    ],
    "stream": false
  }'
```

#### Test Case 3.2: Error Handling - Invalid Model
```bash
curl -X POST "http://localhost:8081/api/llm/chat" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "model": "nonexistent-model",
    "messages": [
      {
        "role": "user",
        "content": "Hello!"
      }
    ],
    "stream": false
  }'
```

**Expected Response:**
```json
{
  "error": "LLM Service Error",
  "message": "Invalid request to Ollama: Model not found"
}
```

#### Test Case 3.3: Error Handling - Missing Authentication
```bash
curl -X POST "http://localhost:8081/api/llm/chat" \
  -H "Content-Type: application/json" \
  -d '{
    "model": "llama2",
    "messages": [
      {
        "role": "user",
        "content": "Hello!"
      }
    ]
  }'
```

**Expected Response:**
```json
{
  "status": 401,
  "error": "Unauthorized",
  "message": "JWT token is missing or invalid"
}
```

#### Test Case 3.4: Error Handling - Insufficient Role
```bash
curl -X GET "http://localhost:8081/api/llm/models" \
  -H "Authorization: Bearer USER_JWT_TOKEN"
```

**Expected Response:**
```json
{
  "status": 403,
  "error": "Forbidden",
  "message": "Access denied: insufficient permissions"
}
```

### Phase 4: Load Testing Examples

#### Test Case 4.1: Concurrent Chat Requests
```bash
# Terminal 1
for i in {1..5}; do
  curl -X POST "http://localhost:8081/api/llm/chat" \
    -H "Authorization: Bearer YOUR_JWT_TOKEN" \
    -H "Content-Type: application/json" \
    -d '{
      "model": "llama2",
      "messages": [
        {
          "role": "user",
          "content": "Request '$i': Say hello!"
        }
      ]
    }' &
done
```

#### Test Case 4.2: Performance Test with Different Models
```bash
# Test Llama2
curl -X POST "http://localhost:8081/api/llm/chat" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Content-Type: application/json" \
  -w "Llama2: %{time_total}s\n" \
  -d '{
    "model": "llama2",
    "messages": [{"role": "user", "content": "Hello!"}]
  }' -o /dev/null

# Test Mistral (if available)
curl -X POST "http://localhost:8081/api/llm/chat" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Content-Type: application/json" \
  -w "Mistral: %{time_total}s\n" \
  -d '{
    "model": "mistral",
    "messages": [{"role": "user", "content": "Hello!"}]
  }' -o /dev/null
```

---

## 🔧 Testing Checklist

### Pre-Testing Requirements
- [ ] **Ollama Server**: Running on `http://localhost:11434`
- [ ] **Llama2 Model**: Downloaded (`ollama pull llama2`)
- [ ] **MySQL Database**: Running and accessible
- [ ] **Application**: Started on `http://localhost:8081`
- [ ] **Postman/cURL**: Ready for API testing

### Authentication Testing
- [ ] User registration works correctly
- [ ] User login returns valid JWT tokens
- [ ] Admin login works with default credentials
- [ ] Token expiration is handled properly
- [ ] Invalid credentials are rejected

### LLM Integration Testing
- [ ] Chat requests with Llama2 model work
- [ ] Chat requests with other models work (if available)
- [ ] Health check returns correct status
- [ ] Models list is accessible to admins only
- [ ] Error handling works for invalid requests
- [ ] Multi-turn conversations work correctly

### Security Testing
- [ ] Unauthenticated requests are rejected (401)
- [ ] Users cannot access admin endpoints (403)
- [ ] Role-based permissions work correctly
- [ ] JWT tokens are validated properly
- [ ] CORS headers are set correctly

### Performance Testing
- [ ] Concurrent requests are handled properly
- [ ] Response times are acceptable (< 5 seconds)
- [ ] Memory usage remains stable
- [ ] Error rates are minimal (< 1%)

---

## 🛠️ Troubleshooting Common Issues

### Issue 1: "Ollama server not available"
**Symptoms**: Health check returns 503 status
**Solutions**:
1. Verify Ollama is installed: `ollama --version`
2. Check if Ollama is running: `ollama list`
3. Start Ollama server: `ollama serve`
4. Verify port 11434 is accessible: `curl http://localhost:11434/api/tags`

### Issue 2: "Model not found"
**Symptoms**: Chat requests fail with model errors
**Solutions**:
1. List available models: `ollama list`
2. Pull required model: `ollama pull llama2`
3. Verify model is downloaded: `ollama list`

### Issue 3: "JWT token invalid"
**Symptoms**: 401 Unauthorized responses
**Solutions**:
1. Check token format (should start with "Bearer ")
2. Verify token hasn't expired
3. Re-login to get fresh token
4. Check JWT secret in application.properties

### Issue 4: "Access denied"
**Symptoms**: 403 Forbidden responses
**Solutions**:
1. Verify user has correct role (USER or ADMIN)
2. Check endpoint permissions in SecurityConfig
3. Use appropriate token (admin vs user)

### Issue 5: "Database connection failed"
**Symptoms**: Application won't start or database errors
**Solutions**:
1. Verify MySQL is running
2. Check database credentials in application.properties
3. Ensure database exists: `CREATE DATABASE onboarding_suite;`

---

## 📊 Test Data Reference

### Default Test Users

| Username | Password | Role | Purpose |
|----------|----------|------|---------|
| `admin` | `admin@123` | ADMIN | System administration |
| `testuser` | `user@123` | USER | Standard user testing |
| `testadmin` | `admin@123` | ADMIN | Additional admin testing |

### Sample Request Payloads

#### Simple Chat Request
```json
{
  "model": "llama2",
  "messages": [
    {
      "role": "user",
      "content": "Hello!"
    }
  ],
  "stream": false
}
```

#### System Prompt Chat
```json
{
  "model": "llama2",
  "messages": [
    {
      "role": "system",
      "content": "You are a helpful coding assistant."
    },
    {
      "role": "user",
      "content": "Help me debug this JavaScript code."
    }
  ],
  "stream": false
}
```

#### Multi-turn Conversation
```json
{
  "model": "llama2",
  "messages": [
    {
      "role": "user",
      "content": "What's the capital of France?"
    },
    {
      "role": "assistant",
      "content": "The capital of France is Paris."
    },
    {
      "role": "user",
      "content": "Tell me more about Paris."
    }
  ],
  "stream": false
}
```

---

## 🚀 Advanced Testing Scripts

### Automated Testing Script (Bash)

```bash
#!/bin/bash

BASE_URL="http://localhost:8081"
JWT_TOKEN=""

echo "🧪 Starting Llama-Project API Tests"
echo "=================================="

# Test 1: Health Check
echo -e "\n1. Testing Health Check..."
curl -s -X GET "$BASE_URL/api/llm/health" \
  -H "Authorization: Bearer $JWT_TOKEN" \
  | jq '.'

# Test 2: Chat Request
echo -e "\n2. Testing Chat Request..."
curl -s -X POST "$BASE_URL/api/llm/chat" \
  -H "Authorization: Bearer $JWT_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "model": "llama2",
    "messages": [{"role": "user", "content": "Hello!"}],
    "stream": false
  }' \
  | jq '.'

# Test 3: Admin Models (if admin token available)
echo -e "\n3. Testing Admin Models..."
curl -s -X GET "$BASE_URL/api/llm/models" \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  | jq '.'

echo -e "\n✅ Testing completed!"
```

### Postman Test Scripts

#### Authentication Test Script
```javascript
pm.test("Status code is 200", function () {
    pm.response.to.have.status(200);
});

pm.test("Response has access token", function () {
    const response = pm.response.json();
    pm.expect(response.data.accessToken).to.exist;
    pm.expect(response.data.tokenType).to.eql("Bearer");
});

pm.test("User data is correct", function () {
    const response = pm.response.json();
    pm.expect(response.data.user.username).to.eql("testuser");
    pm.expect(response.data.user.roles).to.include("ROLE_USER");
});
```

#### LLM Chat Test Script
```javascript
pm.test("Status code is 200", function () {
    pm.response.to.have.status(200);
});

pm.test("Response has required fields", function () {
    const response = pm.response.json();
    pm.expect(response.model).to.exist;
    pm.expect(response.message).to.exist;
    pm.expect(response.message.role).to.eql("assistant");
    pm.expect(response.message.content).to.be.a("string");
    pm.expect(response.done).to.eql(true);
});
```

---

## 📈 Performance Benchmarks

### Expected Performance Metrics

| Metric | Expected Value | Notes |
|--------|---------------|-------|
| **Response Time** | < 5 seconds | For typical chat requests |
| **Concurrent Users** | 10-50 users | Depending on hardware |
| **Error Rate** | < 1% | Under normal load |
| **Memory Usage** | < 512 MB | Base application memory |
| **CPU Usage** | < 50% | Average CPU utilization |

### Load Testing Tools

1. **Apache JMeter**: For comprehensive load testing
2. **Artillery**: For real-time performance testing
3. **k6**: For scriptable load testing
4. **Postman Runner**: For basic load testing

---

## 🔍 Monitoring & Debugging

### Application Logs
- **Location**: `logs/application.log`
- **Key Patterns**:
  - `INFO` - Normal operations
  - `WARN` - Warning conditions
  - `ERROR` - Error conditions
  - `DEBUG` - Detailed debugging info

### Common Log Patterns

#### Successful Chat Request
```
INFO  - Received chat request for model: llama2
DEBUG - Sending chat request to Ollama with model: llama2
DEBUG - Received response from Ollama for model: llama2
INFO  - Chat request completed successfully for model: llama2
```

#### Failed Authentication
```
WARN  - JWT token validation failed: Token expired
ERROR - Authentication failed for user: invalid_token
```

#### Ollama Connection Issues
```
WARN  - Ollama server is not available at http://localhost:11434
ERROR - Failed to communicate with Ollama: Connection refused
```

---

## 📋 Test Report Template

```markdown
# 🧪 Test Report - Llama-Project

## Test Environment
- **Application Version**: v1.0.0
- **Ollama Version**: [version]
- **Database**: MySQL 8
- **Test Date**: [date]
- **Tester**: [name]

## Test Results Summary

### ✅ Passed Tests
- [ ] User Registration
- [ ] User Login
- [ ] Admin Login
- [ ] Basic Chat Request
- [ ] Health Check
- [ ] Role-based Access Control

### ❌ Failed Tests
- [ ] [Test name] - [failure reason]

### ⚠️ Warnings
- [ ] [Warning description]

## Performance Metrics
- **Average Response Time**: [time]ms
- **Error Rate**: [percentage]%
- **Concurrent Users Supported**: [number]

## Issues Found
1. **[Issue description]**
   - **Severity**: [High/Medium/Low]
   - **Steps to Reproduce**: [steps]
   - **Expected vs Actual**: [description]

## Recommendations
- [ ] [Recommendation 1]
- [ ] [Recommendation 2]

## Conclusion
[Overall assessment of the testing results]
```

---

## 🎯 Best Practices for API Testing

### Testing Strategy
1. **Unit Testing**: Test individual components
2. **Integration Testing**: Test API endpoints
3. **Load Testing**: Test under concurrent load
4. **Security Testing**: Test authentication and authorization
5. **Error Testing**: Test error conditions and edge cases

### Test Data Management
1. **Use Realistic Data**: Test with production-like data
2. **Data Cleanup**: Clean up test data after tests
3. **Environment Isolation**: Use separate test environments
4. **Data Versioning**: Track test data versions

### Automation
1. **CI/CD Integration**: Automate tests in build pipeline
2. **Scheduled Testing**: Run tests on schedule
3. **Notification Setup**: Alert on test failures
4. **Report Generation**: Automated test reporting

---

## 📞 Support & Resources

### Useful Links
- **Swagger Documentation**: http://localhost:8081/swagger-ui.html
- **API Specification**: http://localhost:8081/v3/api-docs
- **Product Documentation**: See PRODUCT_SPECIFICATION.md

### Getting Help
1. **Check Logs**: Review application logs for errors
2. **Verify Prerequisites**: Ensure all requirements are met
3. **Test Step-by-Step**: Isolate issues by testing components individually
4. **Community Support**: Refer to project documentation

---

**🎉 Happy Testing!**

*Document Version: 1.0.0*
*Last Updated: January 15, 2024*
*Author: Senior Java Developer*
