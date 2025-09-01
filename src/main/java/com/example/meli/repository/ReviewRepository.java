package com.example.meli.repository;

import com.example.meli.model.Review;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repository interface for Review operations.
 */
public interface ReviewRepository {
    
    /**
     * Save a review to the data store
     * @param review the review to save
     * @return the saved review
     */
    Review save(Review review);
    
    /**
     * Find a review by its ID
     * @param id the review ID
     * @return Optional containing the review if found, empty otherwise
     */
    Optional<Review> findById(UUID id);
    
    /**
     * Find all reviews for a specific product
     * @param productId the product ID
     * @return list of reviews for the product
     */
    List<Review> findByProductId(UUID productId);
    
    /**
     * Find all reviews for a specific seller
     * @param sellerId the seller ID
     * @return list of reviews for the seller
     */
    List<Review> findBySellerId(UUID sellerId);
    
    /**
     * Find all reviews
     * @return list of all reviews
     */
    List<Review> findAll();
    
    /**
     * Find reviews by rating
     * @param rating the rating to search for
     * @return list of reviews with the specified rating
     */
    List<Review> findByRating(Integer rating);
    
    /**
     * Find reviews by verified purchase status
     * @param isVerifiedPurchase the verification status
     * @return list of reviews with the specified verification status
     */
    List<Review> findByIsVerifiedPurchase(Boolean isVerifiedPurchase);
    
    /**
     * Delete a review by ID
     * @param id the review ID to delete
     * @return true if deleted, false if not found
     */
    boolean deleteById(UUID id);
    
    /**
     * Check if a review exists by ID
     * @param id the review ID to check
     * @return true if exists, false otherwise
     */
    boolean existsById(UUID id);
    
    /**
     * Count reviews for a specific product
     * @param productId the product ID
     * @return number of reviews for the product
     */
    long countByProductId(UUID productId);
    
    /**
     * Count reviews for a specific seller
     * @param sellerId the seller ID
     * @return number of reviews for the seller
     */
    long countBySellerId(UUID sellerId);
} 