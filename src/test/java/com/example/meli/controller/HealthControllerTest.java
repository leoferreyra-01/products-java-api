package com.example.meli.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class HealthControllerTest {

    @InjectMocks
    private HealthController healthController;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(healthController).build();
    }

    @Test
    void healthCheck_Success() throws Exception {
        // Act & Assert
        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.message").value("MELI Product API is running successfully!"))
                .andExpect(jsonPath("$.version").value("1.0.0"))
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(jsonPath("$.endpoints").isArray())
                .andExpect(jsonPath("$.endpoints").value(org.hamcrest.Matchers.hasSize(5)))
                .andExpect(jsonPath("$.endpoints[0]").value("POST /api/products - Create a product"))
                .andExpect(jsonPath("$.endpoints[1]").value("GET /api/products - Get all products"))
                .andExpect(jsonPath("$.endpoints[2]").value("GET /api/products/{id} - Get product by ID"))
                .andExpect(jsonPath("$.endpoints[3]").value("GET /api/products/category/{category} - Get products by category"))
                .andExpect(jsonPath("$.endpoints[4]").value("DELETE /api/products/{id} - Delete a product"));
    }

    @Test
    void healthCheck_ResponseStructure() throws Exception {
        // Act & Assert
        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$").isMap())
                .andExpect(jsonPath("$.status").isString())
                .andExpect(jsonPath("$.timestamp").isArray())
                .andExpect(jsonPath("$.message").isString())
                .andExpect(jsonPath("$.version").isString())
                .andExpect(jsonPath("$.endpoints").isArray());
    }

    @Test
    void healthCheck_StatusValue() throws Exception {
        // Act & Assert
        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }

    @Test
    void healthCheck_MessageContent() throws Exception {
        // Act & Assert
        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("MELI Product API is running successfully!"));
    }

    @Test
    void healthCheck_VersionFormat() throws Exception {
        // Act & Assert
        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.version").value("1.0.0"));
    }

    @Test
    void healthCheck_TimestampFormat() throws Exception {
        // Act & Assert
        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(jsonPath("$.timestamp").isArray());
    }

    @Test
    void healthCheck_EndpointsCount() throws Exception {
        // Act & Assert
        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.endpoints").value(org.hamcrest.Matchers.hasSize(5)));
    }

    @Test
    void healthCheck_EndpointsContent() throws Exception {
        // Act & Assert
        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.endpoints[0]").value("POST /api/products - Create a product"))
                .andExpect(jsonPath("$.endpoints[1]").value("GET /api/products - Get all products"))
                .andExpect(jsonPath("$.endpoints[2]").value("GET /api/products/{id} - Get product by ID"))
                .andExpect(jsonPath("$.endpoints[3]").value("GET /api/products/category/{category} - Get products by category"))
                .andExpect(jsonPath("$.endpoints[4]").value("DELETE /api/products/{id} - Delete a product"));
    }

    @Test
    void healthCheck_ResponseTime() throws Exception {
        // Act & Assert
        long startTime = System.currentTimeMillis();
        
        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk());
        
        long endTime = System.currentTimeMillis();
        long responseTime = endTime - startTime;
        
        // Response should be fast (less than 100ms for a simple health check)
        org.junit.jupiter.api.Assertions.assertTrue(responseTime < 100, 
            "Health check response time should be fast, but was: " + responseTime + "ms");
    }

    @Test
    void healthCheck_ContentType() throws Exception {
        // Act & Assert
        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"));
    }

    @Test
    void healthCheck_NoAuthenticationRequired() throws Exception {
        // Act & Assert - Health endpoint should be accessible without authentication
        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk());
    }
} 