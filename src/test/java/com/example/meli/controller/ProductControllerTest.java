package com.example.meli.controller;

import com.example.meli.dto.CreateProductRequest;
import com.example.meli.dto.ProductDetailResponse;
import com.example.meli.model.Product;
import com.example.meli.service.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import com.example.meli.exception.GlobalExceptionHandler;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {

    @Mock
    private ProductService productService;

    @InjectMocks
    private ProductController productController;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(productController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
    }

    @Test
    void createProduct_Success() throws Exception {
        // Arrange
        UUID productId = UUID.randomUUID();
        CreateProductRequest request = new CreateProductRequest();
        request.setName("Test Product");
        request.setDescription("Test Description");
        request.setPrice(new BigDecimal("99.99"));
        request.setCategory("Electronics");
        request.setStock(10);

        Product createdProduct = new Product();
        createdProduct.setId(productId);
        createdProduct.setName(request.getName());
        createdProduct.setDescription(request.getDescription());
        createdProduct.setPrice(request.getPrice());
        createdProduct.setCategory(request.getCategory());
        createdProduct.setStock(request.getStock());

        when(productService.createProduct(any(CreateProductRequest.class))).thenReturn(createdProduct);

        // Act & Assert
        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(productId.toString()))
                .andExpect(jsonPath("$.name").value("Test Product"))
                .andExpect(jsonPath("$.description").value("Test Description"))
                .andExpect(jsonPath("$.price").value(99.99))
                .andExpect(jsonPath("$.category").value("Electronics"))
                .andExpect(jsonPath("$.stock").value(10));

        verify(productService).createProduct(any(CreateProductRequest.class));
    }

    @Test
    void createProduct_ValidationFailure_MissingName() throws Exception {
        // Arrange
        CreateProductRequest request = new CreateProductRequest();
        request.setDescription("Test Description");
        request.setPrice(new BigDecimal("99.99"));
        request.setCategory("Electronics");
        request.setStock(10);
        // Missing name - should fail validation

        // Act & Assert
        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.errors.name").value("Product name is required"));

        verify(productService, never()).createProduct(any());
    }

    @Test
    void createProduct_ValidationFailure_InvalidPrice() throws Exception {
        // Arrange
        CreateProductRequest request = new CreateProductRequest();
        request.setName("Test Product");
        request.setDescription("Test Description");
        request.setPrice(new BigDecimal("-10.00")); // Negative price - invalid
        request.setCategory("Electronics");
        request.setStock(10);

        // Act & Assert
        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.errors.price").value("Product price must be positive"));

        verify(productService, never()).createProduct(any());
    }

    @Test
    void getProductById_Success() throws Exception {
        // Arrange
        UUID productId = UUID.randomUUID();
        Product product = new Product();
        product.setId(productId);
        product.setName("Test Product");
        product.setDescription("Test Description");
        product.setPrice(new BigDecimal("99.99"));
        product.setCategory("Electronics");
        product.setStock(10);

        when(productService.getProductById(productId)).thenReturn(product);

        // Act & Assert
        mockMvc.perform(get("/api/products/{id}", productId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(productId.toString()))
                .andExpect(jsonPath("$.name").value("Test Product"))
                .andExpect(jsonPath("$.description").value("Test Description"))
                .andExpect(jsonPath("$.price").value(99.99))
                .andExpect(jsonPath("$.category").value("Electronics"))
                .andExpect(jsonPath("$.stock").value(10));

        verify(productService).getProductById(productId);
    }

    @Test
    void getProductById_NotFound() throws Exception {
        // Arrange
        UUID productId = UUID.randomUUID();
        when(productService.getProductById(productId))
                .thenThrow(new RuntimeException("Product not found"));

        // Act & Assert
        mockMvc.perform(get("/api/products/{id}", productId))
                .andExpect(status().isNotFound());

        verify(productService).getProductById(productId);
    }

    @Test
    void getProductById_InvalidUUID() throws Exception {
        // Arrange - Invalid UUID format
        String invalidId = "invalid-uuid";

        // Act & Assert
        mockMvc.perform(get("/api/products/{id}", invalidId))
                .andExpect(status().isNotFound());

        verify(productService, never()).getProductById(any());
    }

    @Test
    void getProductDetails_Success() throws Exception {
        // Arrange
        UUID productId = UUID.randomUUID();
        ProductDetailResponse details = new ProductDetailResponse();
        details.setId(productId);
        details.setName("Test Product");
        details.setDescription("Test Description");
        details.setPrice(new BigDecimal("99.99"));
        details.setCategory("Electronics");
        details.setStock(10);

        when(productService.getProductDetails(productId)).thenReturn(details);

        // Act & Assert
        mockMvc.perform(get("/api/products/{id}/details", productId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(productId.toString()))
                .andExpect(jsonPath("$.name").value("Test Product"))
                .andExpect(jsonPath("$.description").value("Test Description"))
                .andExpect(jsonPath("$.price").value(99.99))
                .andExpect(jsonPath("$.category").value("Electronics"))
                .andExpect(jsonPath("$.stock").value(10));

        verify(productService).getProductDetails(productId);
    }

    @Test
    void getProductDetails_NotFound() throws Exception {
        // Arrange
        UUID productId = UUID.randomUUID();
        when(productService.getProductDetails(productId))
                .thenThrow(new RuntimeException("Product not found"));

        // Act & Assert
        mockMvc.perform(get("/api/products/{id}/details", productId))
                .andExpect(status().isNotFound());

        verify(productService).getProductDetails(productId);
    }

    @Test
    void getAllProducts_Success() throws Exception {
        // Arrange
        Product product1 = new Product();
        product1.setId(UUID.randomUUID());
        product1.setName("Product 1");
        product1.setPrice(new BigDecimal("99.99"));

        Product product2 = new Product();
        product2.setId(UUID.randomUUID());
        product2.setName("Product 2");
        product2.setPrice(new BigDecimal("149.99"));

        List<Product> products = Arrays.asList(product1, product2);

        when(productService.getAllProducts()).thenReturn(products);

        // Act & Assert
        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].name").value("Product 1"))
                .andExpect(jsonPath("$[0].price").value(99.99))
                .andExpect(jsonPath("$[1].name").value("Product 2"))
                .andExpect(jsonPath("$[1].price").value(149.99))
                .andExpect(jsonPath("$.length()").value(products.size()));

        verify(productService).getAllProducts();
    }

    @Test
    void getProductsByCategory_Success() throws Exception {
        // Arrange
        String category = "Electronics";
        Product product = new Product();
        product.setId(UUID.randomUUID());
        product.setName("Electronics Product");
        product.setCategory(category);

        List<Product> products = Arrays.asList(product);

        when(productService.getProductsByCategory(category)).thenReturn(products);

        // Act & Assert
        mockMvc.perform(get("/api/products/category/{category}", category))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].name").value("Electronics Product"))
                .andExpect(jsonPath("$[0].category").value(category))
                .andExpect(jsonPath("$.length()").value(products.size()));

        verify(productService).getProductsByCategory(category);
    }

    @Test
    void deleteProduct_Success() throws Exception {
        // Arrange
        UUID productId = UUID.randomUUID();
        when(productService.deleteProduct(productId)).thenReturn(true);

        // Act & Assert
        mockMvc.perform(delete("/api/products/{id}", productId))
                .andExpect(status().isNoContent());

        verify(productService).deleteProduct(productId);
    }

    @Test
    void deleteProduct_NotFound() throws Exception {
        // Arrange
        UUID productId = UUID.randomUUID();
        when(productService.deleteProduct(productId)).thenReturn(false);

        // Act & Assert
        mockMvc.perform(delete("/api/products/{id}", productId))
                .andExpect(status().isNotFound());

        verify(productService).deleteProduct(productId);
    }
} 