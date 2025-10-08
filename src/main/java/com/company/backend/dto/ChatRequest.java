package com.company.backend.dto;

import lombok.Data;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * DTO for LLM chat requests
 * Used to send chat messages to Ollama API
 *
 * REUSABILITY:
 * This DTO can be reused for any LLM integration
 * Modify validation rules based on your requirements
 *
 * @author Senior Java Developer
 * @version 1.0
 */
@Data
public class ChatRequest {

    /**
     * The model to use for the chat (e.g., "llama2", "mistral", "codellama")
     * If not provided, uses the default model from application.properties
     */
    private String model;

    /**
     * List of messages in the conversation
     * Each message has a role (system, user, assistant) and content
     */
    @NotNull(message = "Messages cannot be null")
    @NotEmpty(message = "At least one message is required")
    private List<Message> messages;

    /**
     * Whether to stream the response
     * If true, response will be streamed chunk by chunk
     * If false, response will be returned as a complete message
     */
    private boolean stream = false;

    /**
     * Message class representing a single message in the conversation
     */
    @Data
    public static class Message {

        /**
         * The role of the message sender
         * Valid values: "system", "user", "assistant"
         */
        @NotNull(message = "Message role cannot be null")
        private String role;

        /**
         * The content of the message
         */
        @NotNull(message = "Message content cannot be null")
        private String content;

        /**
         * Optional: Additional options for the message
         * Can include temperature, top_p, etc.
         */
        private Options options;

        @Data
        public static class Options {
            private Double temperature;
            private Double top_p;
            private Integer top_k;
            private Double repeat_penalty;
            private Integer num_predict;
        }
    }
}
