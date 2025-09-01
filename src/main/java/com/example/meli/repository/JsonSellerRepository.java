package com.example.meli.repository;

import com.example.meli.model.Seller;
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
 * JSON-based implementation of SellerRepository.
 * This implementation persists data to a local JSON file.
 */
@Repository
public class JsonSellerRepository implements SellerRepository {
    
    private static final String DATA_FILE_PATH = "data/sellers.json";
    private final Map<UUID, Seller> sellers = new ConcurrentHashMap<>();
    private final ObjectMapper objectMapper;
    
    public JsonSellerRepository() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        loadSellersFromFile();
    }
    
    @Override
    public Seller save(Seller seller) {
        if (seller.getId() == null) {
            seller.setId(UUID.randomUUID());
        }
        sellers.put(seller.getId(), seller);
        saveSellersToFile();
        return seller;
    }
    
    @Override
    public Optional<Seller> findById(UUID id) {
        return Optional.ofNullable(sellers.get(id));
    }
    
    @Override
    public Optional<Seller> findByUsername(String username) {
        return sellers.values().stream()
                .filter(seller -> username.equals(seller.getUsername()))
                .findFirst();
    }
    
    @Override
    public List<Seller> findAll() {
        return new ArrayList<>(sellers.values());
    }
    
    @Override
    public List<Seller> findByCity(String city) {
        return sellers.values().stream()
                .filter(seller -> city.equalsIgnoreCase(seller.getCity()))
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Seller> findByCountry(String country) {
        return sellers.values().stream()
                .filter(seller -> country.equalsIgnoreCase(seller.getCountry()))
                .collect(Collectors.toList());
    }
    
    @Override
    public boolean deleteById(UUID id) {
        Seller removed = sellers.remove(id);
        if (removed != null) {
            saveSellersToFile();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean existsById(UUID id) {
        return sellers.containsKey(id);
    }
    
    @Override
    public boolean existsByUsername(String username) {
        return sellers.values().stream()
                .anyMatch(seller -> username.equals(seller.getUsername()));
    }
    
    /**
     * Load sellers from the JSON file
     */
    private void loadSellersFromFile() {
        try {
            File file = new File(DATA_FILE_PATH);
            if (file.exists()) {
                List<Seller> loadedSellers = objectMapper.readValue(file, new TypeReference<List<Seller>>() {});
                loadedSellers.forEach(seller -> sellers.put(seller.getId(), seller));
            }
        } catch (IOException e) {
            // If file doesn't exist or can't be read, start with empty sellers
            System.err.println("Could not load sellers from file: " + e.getMessage());
        }
    }
    
    /**
     * Save sellers to the JSON file
     */
    private void saveSellersToFile() {
        try {
            List<Seller> sellerList = new ArrayList<>(sellers.values());
            objectMapper.writeValue(new File(DATA_FILE_PATH), sellerList);
        } catch (IOException e) {
            System.err.println("Could not save sellers to file: " + e.getMessage());
        }
    }
} 