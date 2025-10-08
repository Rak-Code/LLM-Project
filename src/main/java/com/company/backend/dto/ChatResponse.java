package com.company.backend.dto;

import lombok.Data;
import jakarta.validation.constraints.NotNull;

/**
 * DTO for LLM chat responses
 * Used to receive and process responses from Ollama API
 *
 * REUSABILITY:
 * This DTO can be reused for any LLM integration
 * Modify fields based on the specific LLM API response format
 *
 * @author Senior Java Developer
 * @version 1.0
 */
@Data
public class ChatResponse {

    /**
     * The model used for generating the response
     */
    private String model;

    /**
     * The timestamp when the response was created
     */
    private String created_at;

    /**
     * The actual response message
     */
    @NotNull
    private Message message;

    /**
     * Whether this is the final response or part of a stream
     */
    private boolean done;

    /**
     * The reason why the response is done (if applicable)
     */
    private String done_reason;

    /**
     * The total duration of the response generation (in nanoseconds)
     */
    private Long total_duration;

    /**
     * The time spent loading the model (in nanoseconds)
     */
    private Long load_duration;

    /**
     * The number of tokens in the prompt
     */
    private Integer prompt_eval_count;

    /**
     * The time spent evaluating the prompt (in nanoseconds)
     */
    private Long prompt_eval_duration;

    /**
     * The number of tokens in the response
     */
    private Integer eval_count;

    /**
     * The time spent evaluating the response (in nanoseconds)
     */
    private Long eval_duration;

    /**
     * Message class representing the response message
     */
    @Data
    public static class Message {

        /**
         * The role of the message sender (usually "assistant")
         */
        private String role;

        /**
         * The content of the response message
         */
        private String content;

        /**
         * Optional: Images associated with the message (for multimodal models)
         */
        private String[] images;
    }
}
