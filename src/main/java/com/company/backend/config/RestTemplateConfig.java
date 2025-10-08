package com.company.backend.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;

/**
 * Configuration for RestTemplate used by LLM service
 * Provides a configured RestTemplate with appropriate timeouts and settings
 *
 * REUSABILITY:
 * This configuration can be reused for other external API integrations
 * Modify timeout values based on your specific requirements
 *
 * @author Senior Java Developer
 * @version 1.0
 */
@Configuration
public class RestTemplateConfig {

    @Value("${ollama.timeout:30000}")
    private int ollamaTimeout;

    @Value("${ollama.max-retries:3}")
    private int maxRetries;

    /**
     * Configure RestTemplate for LLM service
     * Sets appropriate timeouts and connection settings for Ollama API calls
     *
     * @param builder RestTemplateBuilder for configuration
     * @return Configured RestTemplate
     */
    @Bean("llmRestTemplate")
    @Primary
    public RestTemplate llmRestTemplate(RestTemplateBuilder builder) {
        return builder
                .setConnectTimeout(Duration.ofMillis(ollamaTimeout))
                .setReadTimeout(Duration.ofMillis(ollamaTimeout))
                .requestFactory(() -> {
                    HttpComponentsClientHttpRequestFactory factory = new HttpComponentsClientHttpRequestFactory();
                    factory.setConnectTimeout((int) Duration.ofMillis(ollamaTimeout).toMillis());
                    factory.setReadTimeout((int) Duration.ofMillis(ollamaTimeout).toMillis());
                    return factory;
                })
                .build();
    }

    /**
     * Generic RestTemplate for other services
     * Can be used by other services that need to make HTTP calls
     *
     * @param builder RestTemplateBuilder for configuration
     * @return Configured RestTemplate with default settings
     */
    @Bean("genericRestTemplate")
    public RestTemplate genericRestTemplate(RestTemplateBuilder builder) {
        return builder
                .setConnectTimeout(Duration.ofSeconds(10))
                .setReadTimeout(Duration.ofSeconds(30))
                .build();
    }
}
