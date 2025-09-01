package com.example.meli.repository;

import com.example.meli.model.Product;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * JSON-based implementation of ProductRepository.
 * This implementation persists data to a local JSON file.
 */
@Repository
public class JsonProductRepository implements ProductRepository {
    
    private static final String DATA_FILE_PATH = "data/products.json";
    private final Map<UUID, Product> products = new ConcurrentHashMap<>();
    private final ObjectMapper objectMapper;
    
    public JsonProductRepository() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        loadProductsFromFile();
    }
    
    @Override
    public Product save(Product product) {
        if (product.getId() == null) {
            product.setId(UUID.randomUUID());
        }
        products.put(product.getId(), product);
        saveProductsToFile();
        return product;
    }
    
    @Override
    public Optional<Product> findById(UUID id) {
        return Optional.ofNullable(products.get(id));
    }
    
    @Override
    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }
    
    @Override
    public List<Product> findByCategory(String category) {
        return products.values().stream()
                .filter(product -> category.equalsIgnoreCase(product.getCategory()))
                .collect(Collectors.toList());
    }
    
    @Override
    public boolean deleteById(UUID id) {
        Product removed = products.remove(id);
        if (removed != null) {
            saveProductsToFile();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean existsById(UUID id) {
        return products.containsKey(id);
    }
    
    /**
     * Load products from the JSON file
     */
    private void loadProductsFromFile() {
        try {
            File file = new File(DATA_FILE_PATH);
            if (file.exists()) {
                List<Product> loadedProducts = objectMapper.readValue(file, new TypeReference<List<Product>>() {});
                loadedProducts.forEach(product -> products.put(product.getId(), product));
            }
        } catch (IOException e) {
            // If file doesn't exist or can't be read, start with empty products
            System.err.println("Could not load products from file: " + e.getMessage());
        }
    }
    
    /**
     * Save products to the JSON file
     */
    private void saveProductsToFile() {
        try {
            List<Product> productList = new ArrayList<>(products.values());
            objectMapper.writeValue(new File(DATA_FILE_PATH), productList);
        } catch (IOException e) {
            System.err.println("Could not save products to file: " + e.getMessage());
        }
    }
} 