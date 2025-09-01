package com.example.meli.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import jakarta.annotation.PostConstruct;

/**
 * Configuration class for environment variables and sensitive configuration.
 * This class validates that required environment variables are set.
 */
@Configuration
public class EnvironmentConfig {

    @Value("${meli.api.key:mel1-s3cr3t-k3y-2024}")
    private String apiKey;

    @Value("${server.port:3000}")
    private int serverPort;

    /**
     * Validate that required environment variables are set
     */
    @PostConstruct
    public void validateEnvironment() {
        System.out.println("✅ Environment configuration loaded successfully:");
        System.out.println("   - API Key: " + maskApiKey(apiKey));
        System.out.println("   - Server Port: " + serverPort);
        
        if (apiKey.equals("mel1-s3cr3t-k3y-2024")) {
            System.out.println("⚠️  WARNING: Using default API key. " +
                "For production, please set a custom MELI_API_KEY in your .env file.");
        }
    }

    /**
     * Mask the API key for secure logging
     */
    private String maskApiKey(String apiKey) {
        if (apiKey == null || apiKey.length() <= 8) {
            return "***";
        }
        return apiKey.substring(0, 4) + "..." + apiKey.substring(apiKey.length() - 4);
    }

    public String getApiKey() {
        return apiKey;
    }

    public int getServerPort() {
        return serverPort;
    }
} 