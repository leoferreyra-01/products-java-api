package com.example.meli.controller;

import com.example.meli.dto.CreateSellerRequest;
import com.example.meli.model.Seller;
import com.example.meli.service.SellerService;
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

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class SellerControllerTest {

    @Mock
    private SellerService sellerService;

    @InjectMocks
    private SellerController sellerController;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(sellerController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
    }

    @Test
    void createSeller_Success() throws Exception {
        // Arrange
        UUID sellerId = UUID.randomUUID();
        CreateSellerRequest request = new CreateSellerRequest();
        request.setName("Test Store");
        request.setUsername("teststore");
        request.setEmail("test@store.com");
        request.setPhone("+54 11 1234-5678");
        request.setLocation("Microcentro");
        request.setCity("Buenos Aires");
        request.setCountry("Argentina");

        Seller createdSeller = new Seller();
        createdSeller.setId(sellerId);
        createdSeller.setName(request.getName());
        createdSeller.setUsername(request.getUsername());
        createdSeller.setEmail(request.getEmail());
        createdSeller.setPhone(request.getPhone());
        createdSeller.setLocation(request.getLocation());
        createdSeller.setCity(request.getCity());
        createdSeller.setCountry(request.getCountry());
        createdSeller.setCreatedAt(LocalDateTime.now());

        when(sellerService.createSeller(any(CreateSellerRequest.class))).thenReturn(createdSeller);

        // Act & Assert
        mockMvc.perform(post("/api/sellers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(sellerId.toString()))
                .andExpect(jsonPath("$.name").value("Test Store"))
                .andExpect(jsonPath("$.username").value("teststore"))
                .andExpect(jsonPath("$.email").value("test@store.com"))
                .andExpect(jsonPath("$.phone").value("+54 11 1234-5678"))
                .andExpect(jsonPath("$.location").value("Microcentro"))
                .andExpect(jsonPath("$.city").value("Buenos Aires"))
                .andExpect(jsonPath("$.country").value("Argentina"));

        verify(sellerService).createSeller(any(CreateSellerRequest.class));
    }

    @Test
    void createSeller_ValidationFailure_MissingName() throws Exception {
        // Arrange
        CreateSellerRequest request = new CreateSellerRequest();
        request.setUsername("teststore");
        request.setEmail("test@store.com");
        // Missing name - should fail validation

        // Act & Assert
        mockMvc.perform(post("/api/sellers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.errors.name").value("Seller name is required"));

        verify(sellerService, never()).createSeller(any());
    }

    @Test
    void createSeller_ValidationFailure_InvalidEmail() throws Exception {
        // Arrange
        CreateSellerRequest request = new CreateSellerRequest();
        request.setName("Test Store");
        request.setUsername("teststore");
        request.setEmail("invalid-email"); // Invalid email format
        request.setPhone("+54 11 1234-5678");

        // Act & Assert
        mockMvc.perform(post("/api/sellers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.errors.email").value("Email must be valid"));

        verify(sellerService, never()).createSeller(any());
    }

    @Test
    void createSeller_ServiceException() throws Exception {
        // Arrange
        CreateSellerRequest request = new CreateSellerRequest();
        request.setName("Test Store");
        request.setUsername("teststore");
        request.setEmail("test@store.com");
        request.setPhone("+54 11 1234-5678");
        request.setLocation("Microcentro");
        request.setCity("Buenos Aires");
        request.setCountry("Argentina");

        when(sellerService.createSeller(any(CreateSellerRequest.class)))
                .thenThrow(new RuntimeException("Username already exists"));

        // Act & Assert
        mockMvc.perform(post("/api/sellers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());

        verify(sellerService).createSeller(any(CreateSellerRequest.class));
    }

    @Test
    void getSellerById_Success() throws Exception {
        // Arrange
        UUID sellerId = UUID.randomUUID();
        Seller seller = new Seller();
        seller.setId(sellerId);
        seller.setName("Test Store");
        seller.setUsername("teststore");
        seller.setEmail("test@store.com");
        seller.setCity("Buenos Aires");
        seller.setCountry("Argentina");

        when(sellerService.getSellerById(sellerId)).thenReturn(seller);

        // Act & Assert
        mockMvc.perform(get("/api/sellers/{id}", sellerId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(sellerId.toString()))
                .andExpect(jsonPath("$.name").value("Test Store"))
                .andExpect(jsonPath("$.username").value("teststore"))
                .andExpect(jsonPath("$.email").value("test@store.com"))
                .andExpect(jsonPath("$.city").value("Buenos Aires"))
                .andExpect(jsonPath("$.country").value("Argentina"));

        verify(sellerService).getSellerById(sellerId);
    }

    @Test
    void getSellerById_NotFound() throws Exception {
        // Arrange
        UUID sellerId = UUID.randomUUID();
        when(sellerService.getSellerById(sellerId))
                .thenThrow(new RuntimeException("Seller not found"));

        // Act & Assert
        mockMvc.perform(get("/api/sellers/{id}", sellerId))
                .andExpect(status().isNotFound());

        verify(sellerService).getSellerById(sellerId);
    }

    @Test
    void getSellerById_InvalidUUID() throws Exception {
        // Arrange - Invalid UUID format
        String invalidId = "invalid-uuid";

        // Act & Assert
        mockMvc.perform(get("/api/sellers/{id}", invalidId))
                .andExpect(status().isNotFound());

        verify(sellerService, never()).getSellerById(any());
    }

    @Test
    void getSellerByUsername_Success() throws Exception {
        // Arrange
        String username = "teststore";
        Seller seller = new Seller();
        seller.setId(UUID.randomUUID());
        seller.setName("Test Store");
        seller.setUsername(username);
        seller.setEmail("test@store.com");

        when(sellerService.getSellerByUsername(username)).thenReturn(seller);

        // Act & Assert
        mockMvc.perform(get("/api/sellers/username/{username}", username))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value(username))
                .andExpect(jsonPath("$.name").value("Test Store"))
                .andExpect(jsonPath("$.email").value("test@store.com"));

        verify(sellerService).getSellerByUsername(username);
    }

    @Test
    void getSellerByUsername_NotFound() throws Exception {
        // Arrange
        String username = "nonexistent";
        when(sellerService.getSellerByUsername(username))
                .thenThrow(new RuntimeException("Seller not found"));

        // Act & Assert
        mockMvc.perform(get("/api/sellers/username/{username}", username))
                .andExpect(status().isNotFound());

        verify(sellerService).getSellerByUsername(username);
    }

    @Test
    void getAllSellers_Success() throws Exception {
        // Arrange
        Seller seller1 = new Seller();
        seller1.setId(UUID.randomUUID());
        seller1.setName("Store 1");
        seller1.setUsername("store1");

        Seller seller2 = new Seller();
        seller2.setId(UUID.randomUUID());
        seller2.setName("Store 2");
        seller2.setUsername("store2");

        List<Seller> sellers = Arrays.asList(seller1, seller2);

        when(sellerService.getAllSellers()).thenReturn(sellers);

        // Act & Assert
        mockMvc.perform(get("/api/sellers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].name").value("Store 1"))
                .andExpect(jsonPath("$[0].username").value("store1"))
                .andExpect(jsonPath("$[1].name").value("Store 2"))
                .andExpect(jsonPath("$[1].username").value("store2"))
                .andExpect(jsonPath("$.length()").value(sellers.size()));

        verify(sellerService).getAllSellers();
    }

    @Test
    void getSellersByCity_Success() throws Exception {
        // Arrange
        String city = "Buenos Aires";
        Seller seller = new Seller();
        seller.setId(UUID.randomUUID());
        seller.setName("Buenos Aires Store");
        seller.setCity(city);

        List<Seller> sellers = Arrays.asList(seller);

        when(sellerService.getSellersByCity(city)).thenReturn(sellers);

        // Act & Assert
        mockMvc.perform(get("/api/sellers/city/{city}", city))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].name").value("Buenos Aires Store"))
                .andExpect(jsonPath("$[0].city").value(city))
                .andExpect(jsonPath("$.length()").value(sellers.size()));

        verify(sellerService).getSellersByCity(city);
    }

    @Test
    void getSellersByCountry_Success() throws Exception {
        // Arrange
        String country = "Argentina";
        Seller seller = new Seller();
        seller.setId(UUID.randomUUID());
        seller.setName("Argentine Store");
        seller.setCountry(country);

        List<Seller> sellers = Arrays.asList(seller);

        when(sellerService.getSellersByCountry(country)).thenReturn(sellers);

        // Act & Assert
        mockMvc.perform(get("/api/sellers/country/{country}", country))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].name").value("Argentine Store"))
                .andExpect(jsonPath("$[0].country").value(country))
                .andExpect(jsonPath("$.length()").value(sellers.size()));

        verify(sellerService).getSellersByCountry(country);
    }

    @Test
    void deleteSeller_Success() throws Exception {
        // Arrange
        UUID sellerId = UUID.randomUUID();
        when(sellerService.deleteSeller(sellerId)).thenReturn(true);

        // Act & Assert
        mockMvc.perform(delete("/api/sellers/{id}", sellerId))
                .andExpect(status().isNoContent());

        verify(sellerService).deleteSeller(sellerId);
    }

    @Test
    void deleteSeller_NotFound() throws Exception {
        // Arrange
        UUID sellerId = UUID.randomUUID();
        when(sellerService.deleteSeller(sellerId)).thenReturn(false);

        // Act & Assert
        mockMvc.perform(delete("/api/sellers/{id}", sellerId))
                .andExpect(status().isNotFound());

        verify(sellerService).deleteSeller(sellerId);
    }
} 