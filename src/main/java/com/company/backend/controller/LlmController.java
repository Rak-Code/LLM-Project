package com.company.backend.controller;

import com.company.backend.dto.ChatRequest;
import com.company.backend.dto.ChatResponse;
import com.company.backend.service.LlmService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Controller for LLM operations
 * Provides REST endpoints for chat completion and model management
 *
 * SECURITY:
 * All endpoints require authentication and appropriate role-based access
 * Modify @PreAuthorize annotations based on your RBAC requirements
 *
 * REUSABILITY:
 * This controller can be easily adapted for other LLM providers
 * Simply modify the service injection and endpoint paths
 *
 * @author Senior Java Developer
 * @version 1.0
 */
@RestController
@RequestMapping("/api/llm")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "LLM", description = "LLM chat and model management APIs")
public class LlmController {

    private final LlmService llmService;

    /**
     * Chat completion endpoint
     * Sends a chat request to the LLM and returns the response
     *
     * @param request The chat request containing messages and options
     * @return ResponseEntity with the chat response
     */
    @PostMapping("/chat")
    @Operation(
        summary = "Chat completion",
        description = "Send a chat request to the LLM and get a response"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Chat response received successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid request parameters"),
        @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing authentication"),
        @ApiResponse(responseCode = "403", description = "Forbidden - Insufficient permissions"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<?> chat(
            @Valid @RequestBody ChatRequest request,
            @Parameter(description = "Whether to process the request asynchronously")
            @RequestParam(defaultValue = "false") boolean async) {

        try {
            log.info("Received chat request for model: {}", request.getModel());

            if (async) {
                // Asynchronous processing
                CompletableFuture<ChatResponse> futureResponse = llmService.chatAsync(request);

                // Return immediate acknowledgment for async requests
                Map<String, Object> response = new HashMap<>();
                response.put("message", "Chat request submitted for asynchronous processing");
                response.put("status", "processing");
                response.put("model", request.getModel());

                return ResponseEntity.accepted().body(response);
            } else {
                // Synchronous processing
                ChatResponse response = llmService.chat(request);

                log.info("Chat request completed successfully for model: {}", request.getModel());
                return ResponseEntity.ok(response);
            }

        } catch (LlmService.LlmServiceException e) {
            log.error("LLM service error for chat request: {}", e.getMessage());
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "LLM Service Error");
            errorResponse.put("message", e.getMessage());

            return ResponseEntity.badRequest().body(errorResponse);

        } catch (Exception e) {
            log.error("Unexpected error processing chat request: {}", e.getMessage());
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Internal Server Error");
            errorResponse.put("message", "An unexpected error occurred while processing the chat request");

            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    /**
     * Check Ollama server availability
     * Health check endpoint to verify if the LLM service is available
     *
     * @return ResponseEntity indicating server status
     */
    @GetMapping("/health")
    @Operation(
        summary = "Check LLM service health",
        description = "Check if the Ollama server is available and responding"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "LLM service is available"),
        @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing authentication"),
        @ApiResponse(responseCode = "403", description = "Forbidden - Insufficient permissions"),
        @ApiResponse(responseCode = "503", description = "Service unavailable - LLM server is down")
    })
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> response = new HashMap<>();

        try {
            boolean isAvailable = llmService.isOllamaAvailable();

            if (isAvailable) {
                response.put("status", "available");
                response.put("message", "Ollama server is running and accessible");
                return ResponseEntity.ok(response);
            } else {
                response.put("status", "unavailable");
                response.put("message", "Ollama server is not accessible");
                return ResponseEntity.status(503).body(response);
            }

        } catch (Exception e) {
            log.error("Error checking LLM service health: {}", e.getMessage());
            response.put("status", "error");
            response.put("message", "Error checking LLM service status: " + e.getMessage());
            return ResponseEntity.status(503).body(response);
        }
    }

    /**
     * Get available models
     * Retrieve list of available models from the LLM service
     *
     * @return ResponseEntity with available models
     */
    @GetMapping("/models")
    @PreAuthorize("hasRole('ADMIN')")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(
        summary = "Get available models",
        description = "Retrieve list of available LLM models"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Models retrieved successfully"),
        @ApiResponse(responseCode = "401", description = "Unauthorized - Invalid or missing authentication"),
        @ApiResponse(responseCode = "403", description = "Forbidden - Insufficient permissions"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<?> getAvailableModels() {
        try {
            log.info("Retrieving available LLM models");

            String models = llmService.getAvailableModels();

            log.info("Successfully retrieved available models");
            return ResponseEntity.ok(models);

        } catch (LlmService.LlmServiceException e) {
            log.error("LLM service error retrieving models: {}", e.getMessage());
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "LLM Service Error");
            errorResponse.put("message", e.getMessage());

            return ResponseEntity.badRequest().body(errorResponse);

        } catch (Exception e) {
            log.error("Unexpected error retrieving models: {}", e.getMessage());
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Internal Server Error");
            errorResponse.put("message", "An unexpected error occurred while retrieving models");

            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }
}
