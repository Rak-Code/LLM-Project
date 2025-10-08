# Authentication and Swagger Issue Investigation Todo List

- [x] Examine SecurityConfig.java to understand current authentication setup
- [x] Check LlmController.java to see how the /api/llm/chat endpoint is configured
- [x] Review JwtAuthenticationFilter.java to verify JWT token processing
- [x] Analyze application.properties for authentication-related configurations
- [x] Test authentication endpoints to verify they work correctly
- [x] Identify the root cause of the 401 Unauthorized error
- [ ] Fix the persistent JWT signature validation issue
- [x] Check Swagger/OpenAPI configuration for LLM endpoints
- [x] Ensure "Try it out" buttons appear in Swagger UI for LLM APIs
