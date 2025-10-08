package com.company.backend.service;

import com.company.backend.dto.ChatRequest;
import com.company.backend.dto.ChatResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;

/**
 * Service for handling LLM operations with Ollama
 * Provides methods for chat completion and model management
 *
 * REUSABILITY:
 * This service can be easily adapted for other LLM providers
 * Simply modify the API endpoints and request/response handling
 *
 * @author Senior Java Developer
 * @version 1.0
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class LlmService {

    @Value("${ollama.base-url:http://localhost:11434}")
    private String ollamaBaseUrl;

    @Value("${ollama.default-model:mistral}")
    private String defaultModel;

    @Value("${ollama.timeout:30000}")
    private int timeout;

    @Value("${ollama.max-retries:3}")
    private int maxRetries;

    @Qualifier("llmRestTemplate")
    private final RestTemplate restTemplate;

    /**
     * Send a chat request to Ollama and get a response
     *
     * @param request The chat request containing messages and options
     * @return ChatResponse from Ollama
     * @throws LlmServiceException if there's an error communicating with Ollama
     */
    public ChatResponse chat(ChatRequest request) {
        log.debug("Sending chat request to Ollama with model: {}", request.getModel());

        // Set default model if not provided
        if (request.getModel() == null || request.getModel().isEmpty()) {
            request.setModel(defaultModel);
            log.debug("Using default model: {}", defaultModel);
        }

        // Validate request
        validateChatRequest(request);

        String url = ollamaBaseUrl + "/api/chat";

        try {
            // Create HTTP headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            // Create HTTP entity
            HttpEntity<ChatRequest> entity = new HttpEntity<>(request, headers);

            // Make the request with timeout
            ResponseEntity<ChatResponse> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                entity,
                ChatResponse.class
            );

            log.debug("Received response from Ollama for model: {}", request.getModel());

            if (response.getBody() == null) {
                throw new LlmServiceException("Empty response from Ollama");
            }

            return response.getBody();

        } catch (HttpClientErrorException e) {
            log.error("Client error calling Ollama API: {}", e.getMessage());
            throw new LlmServiceException("Invalid request to Ollama: " + e.getMessage(), e);
        } catch (HttpServerErrorException e) {
            log.error("Server error from Ollama API: {}", e.getMessage());
            throw new LlmServiceException("Ollama server error: " + e.getMessage(), e);
        } catch (Exception e) {
            log.error("Unexpected error calling Ollama API: {}", e.getMessage());
            throw new LlmServiceException("Failed to communicate with Ollama: " + e.getMessage(), e);
        }
    }

    /**
     * Send a chat request asynchronously
     *
     * @param request The chat request containing messages and options
     * @return CompletableFuture with ChatResponse
     */
    public CompletableFuture<ChatResponse> chatAsync(ChatRequest request) {
        return CompletableFuture.supplyAsync(() -> chat(request));
    }

    /**
     * Check if Ollama server is available and responding
     *
     * @return true if Ollama is available, false otherwise
     */
    public boolean isOllamaAvailable() {
        try {
            String url = ollamaBaseUrl + "/api/tags";
            ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                log.debug("Ollama server is available at {}", ollamaBaseUrl);
                return true;
            }
        } catch (Exception e) {
            log.warn("Ollama server is not available at {}: {}", ollamaBaseUrl, e.getMessage());
        }

        return false;
    }

    /**
     * Get available models from Ollama
     *
     * @return JSON string containing available models
     * @throws LlmServiceException if unable to retrieve models
     */
    public String getAvailableModels() {
        String url = ollamaBaseUrl + "/api/tags";

        try {
            ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                log.debug("Successfully retrieved available models from Ollama");
                return response.getBody();
            } else {
                throw new LlmServiceException("Failed to retrieve models: HTTP " + response.getStatusCode());
            }
        } catch (Exception e) {
            log.error("Error retrieving models from Ollama: {}", e.getMessage());
            throw new LlmServiceException("Unable to retrieve available models: " + e.getMessage(), e);
        }
    }

    /**
     * Validate the chat request before sending to Ollama
     *
     * @param request The chat request to validate
     * @throws LlmServiceException if validation fails
     */
    private void validateChatRequest(ChatRequest request) {
        if (request == null) {
            throw new LlmServiceException("Chat request cannot be null");
        }

        if (request.getMessages() == null || request.getMessages().isEmpty()) {
            throw new LlmServiceException("At least one message is required");
        }

        // Validate each message
        for (ChatRequest.Message message : request.getMessages()) {
            if (message.getRole() == null || message.getRole().trim().isEmpty()) {
                throw new LlmServiceException("Message role cannot be null or empty");
            }

            if (message.getContent() == null || message.getContent().trim().isEmpty()) {
                throw new LlmServiceException("Message content cannot be null or empty");
            }

            // Validate role values
            String role = message.getRole().toLowerCase();
            if (!role.equals("system") && !role.equals("user") && !role.equals("assistant")) {
                throw new LlmServiceException("Invalid message role: " + message.getRole() +
                    ". Must be 'system', 'user', or 'assistant'");
            }
        }
    }

    /**
     * Custom exception for LLM service errors
     */
    public static class LlmServiceException extends RuntimeException {
        public LlmServiceException(String message) {
            super(message);
        }

        public LlmServiceException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}
