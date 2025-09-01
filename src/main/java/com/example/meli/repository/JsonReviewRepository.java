package com.example.meli.repository;

import com.example.meli.model.Review;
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
 * JSON-based implementation of ReviewRepository.
 * This implementation persists data to a local JSON file.
 */
@Repository
public class JsonReviewRepository implements ReviewRepository {
    
    private static final String DATA_FILE_PATH = "data/reviews.json";
    private final Map<UUID, Review> reviews = new ConcurrentHashMap<>();
    private final ObjectMapper objectMapper;
    
    public JsonReviewRepository() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        loadReviewsFromFile();
    }
    
    @Override
    public Review save(Review review) {
        if (review.getId() == null) {
            review.setId(UUID.randomUUID());
        }
        reviews.put(review.getId(), review);
        saveReviewsToFile();
        return review;
    }
    
    @Override
    public Optional<Review> findById(UUID id) {
        return Optional.ofNullable(reviews.get(id));
    }
    
    @Override
    public List<Review> findByProductId(UUID productId) {
        return reviews.values().stream()
                .filter(review -> productId.equals(review.getProductId()))
                .sorted((r1, r2) -> r2.getReviewDate().compareTo(r1.getReviewDate()))
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Review> findBySellerId(UUID sellerId) {
        return reviews.values().stream()
                .filter(review -> sellerId.equals(review.getSellerId()))
                .sorted((r1, r2) -> r2.getReviewDate().compareTo(r1.getReviewDate()))
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Review> findAll() {
        return new ArrayList<>(reviews.values());
    }
    
    @Override
    public List<Review> findByRating(Integer rating) {
        return reviews.values().stream()
                .filter(review -> rating.equals(review.getRating()))
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Review> findByIsVerifiedPurchase(Boolean isVerifiedPurchase) {
        return reviews.values().stream()
                .filter(review -> isVerifiedPurchase.equals(review.getIsVerifiedPurchase()))
                .collect(Collectors.toList());
    }
    
    @Override
    public boolean deleteById(UUID id) {
        Review removed = reviews.remove(id);
        if (removed != null) {
            saveReviewsToFile();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean existsById(UUID id) {
        return reviews.containsKey(id);
    }
    
    @Override
    public long countByProductId(UUID productId) {
        return reviews.values().stream()
                .filter(review -> productId.equals(review.getProductId()))
                .count();
    }
    
    @Override
    public long countBySellerId(UUID sellerId) {
        return reviews.values().stream()
                .filter(review -> sellerId.equals(review.getSellerId()))
                .count();
    }
    
    /**
     * Load reviews from the JSON file
     */
    private void loadReviewsFromFile() {
        try {
            File file = new File(DATA_FILE_PATH);
            if (file.exists()) {
                List<Review> loadedReviews = objectMapper.readValue(file, new TypeReference<List<Review>>() {});
                loadedReviews.forEach(review -> reviews.put(review.getId(), review));
            }
        } catch (IOException e) {
            // If file doesn't exist or can't be read, start with empty reviews
            System.err.println("Could not load reviews from file: " + e.getMessage());
        }
    }
    
    /**
     * Save reviews to the JSON file
     */
    private void saveReviewsToFile() {
        try {
            List<Review> reviewList = new ArrayList<>(reviews.values());
            objectMapper.writeValue(new File(DATA_FILE_PATH), reviewList);
        } catch (IOException e) {
            System.err.println("Could not save reviews to file: " + e.getMessage());
        }
    }
} 